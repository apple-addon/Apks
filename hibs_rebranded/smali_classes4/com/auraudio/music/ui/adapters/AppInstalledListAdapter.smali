.class public Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter$UninstallButtonClickLisebter;,
        Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter$ViewHolder;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "AppInstalledListAdapter"


# instance fields
.field private mActivity:Landroid/app/Activity;

.field private mContext:Landroid/content/Context;

.field private mData:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/AppInstalledInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mInflater:Landroid/view/LayoutInflater;

.field private final mListener:Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter$UninstallButtonClickLisebter;

.field private model:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/app/Activity;)V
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
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;->mData:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;->model:I

    .line 13
    .line 14
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;->mContext:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;->mActivity:Landroid/app/Activity;

    .line 17
    .line 18
    const-string p2, "layout_inflater"

    .line 19
    .line 20
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Landroid/view/LayoutInflater;

    .line 25
    .line 26
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 27
    .line 28
    new-instance p1, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter$UninstallButtonClickLisebter;

    .line 29
    .line 30
    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter$UninstallButtonClickLisebter;-><init>(Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;->mListener:Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter$UninstallButtonClickLisebter;

    .line 34
    .line 35
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;->mData:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;->mData:Ljava/util/List;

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

.method public getData()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/AppInstalledInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;->mData:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;->mData:Ljava/util/List;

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
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 5
    .line 6
    const v1, 0x7f0d007e

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2, v1, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    new-instance p3, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter$ViewHolder;

    .line 14
    .line 15
    invoke-direct {p3, p0}, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter$ViewHolder;-><init>(Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;)V

    .line 16
    .line 17
    .line 18
    const v1, 0x7f0a00ab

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
    iput-object v1, p3, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter$ViewHolder;->appName:Landroid/widget/TextView;

    .line 28
    .line 29
    const v1, 0x7f0a00a6

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Landroid/widget/ImageView;

    .line 37
    .line 38
    iput-object v1, p3, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter$ViewHolder;->Icon:Landroid/widget/ImageView;

    .line 39
    .line 40
    const v1, 0x7f0a099b

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Landroid/widget/TextView;

    .line 48
    .line 49
    iput-object v1, p3, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter$ViewHolder;->uninstalled:Landroid/widget/TextView;

    .line 50
    .line 51
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;->mListener:Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter$UninstallButtonClickLisebter;

    .line 52
    .line 53
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    check-cast p3, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter$ViewHolder;

    .line 65
    .line 66
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;->mData:Ljava/util/List;

    .line 67
    .line 68
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    check-cast v1, Lcom/auraudio/music/tools/AppInstalledInfo;

    .line 73
    .line 74
    iget-object v2, p3, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter$ViewHolder;->Icon:Landroid/widget/ImageView;

    .line 75
    .line 76
    invoke-virtual {v1}, Lcom/auraudio/music/tools/AppInstalledInfo;->getIcon()Landroid/graphics/drawable/Drawable;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 81
    .line 82
    .line 83
    iget-object v2, p3, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter$ViewHolder;->appName:Landroid/widget/TextView;

    .line 84
    .line 85
    invoke-virtual {v1}, Lcom/auraudio/music/tools/AppInstalledInfo;->getApp_label()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 90
    .line 91
    .line 92
    iget-object v2, p3, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter$ViewHolder;->uninstalled:Landroid/widget/TextView;

    .line 93
    .line 94
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    const v3, 0x7f0a00a7

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2, v3, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    iget-object v2, p3, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter$ViewHolder;->uninstalled:Landroid/widget/TextView;

    .line 109
    .line 110
    const v3, 0x7f08048c

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1, v2, v3}, Lcom/auraudio/music/skinloader/a;->W(Landroid/view/View;I)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v1}, Lcom/auraudio/music/tools/AppInstalledInfo;->isSystemApp()Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-eqz p1, :cond_1

    .line 121
    .line 122
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter$ViewHolder;->uninstalled:Landroid/widget/TextView;

    .line 123
    .line 124
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setEnabled(Z)V

    .line 125
    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_1
    iget-object p1, p3, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter$ViewHolder;->uninstalled:Landroid/widget/TextView;

    .line 129
    .line 130
    const/4 p3, 0x1

    .line 131
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setEnabled(Z)V

    .line 132
    .line 133
    .line 134
    :goto_1
    return-object p2
.end method

.method public setData(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/AppInstalledInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;->mData:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;->mData:Ljava/util/List;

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

.method public setType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/adapters/AppInstalledListAdapter;->model:I

    .line 2
    .line 3
    return-void
.end method

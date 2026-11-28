.class public Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;
.super Lcom/auraudio/music/Presenter/BasePresenter;
.source "SourceFile"

# interfaces
.implements Lt5/B;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$LvOnClickListener;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "OnlineSourceListFragmen"


# instance fields
.field private currentSource:Ljava/lang/String;

.field lastSelectedPosition:I

.field private lastTheme:Ljava/lang/String;

.field mActivity:Landroid/app/Activity;

.field mContext:Landroid/content/Context;

.field mList_Fragment:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field mList_ListMenuInteger:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field mList_ListMenuString:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field mView:Lt5/B$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/BasePresenter;-><init>()V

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
    iput-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mList_ListMenuString:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mList_ListMenuInteger:Ljava/util/List;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mList_Fragment:Ljava/util/List;

    .line 24
    .line 25
    const-string v0, ""

    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->currentSource:Ljava/lang/String;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->lastTheme:Ljava/lang/String;

    .line 30
    .line 31
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->updateFragmentListDatas(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->onViewPageSelected(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->ensurePosition(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private ensurePosition(Ljava/lang/String;)I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mList_ListMenuString:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mList_ListMenuString:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    return v0

    .line 25
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p1, -0x1

    .line 29
    return p1
.end method

.method private initViewPagerListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mView:Lt5/B$a;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/B$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mView:Lt5/B$a;

    .line 13
    .line 14
    invoke-interface {v0}, Lt5/B$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$2;

    .line 19
    .line 20
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$2;-><init>(Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
    return-void
.end method

.method private notifyFragmentHidden(I)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->lastSelectedPosition:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mList_Fragment:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ge v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mList_Fragment:Ljava/util/List;

    .line 12
    .line 13
    iget v1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->lastSelectedPosition:I

    .line 14
    .line 15
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroidx/fragment/app/Fragment;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mList_Fragment:Ljava/util/List;

    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-ge p1, v0, :cond_1

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mList_Fragment:Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Landroidx/fragment/app/Fragment;

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    invoke-virtual {p1, v0}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method private onViewPageSelected(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mView:Lt5/B$a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt5/B$a;->updateSelectPosition(I)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setListFragmentPosition(I)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->notifyFragmentHidden(I)V

    .line 14
    .line 15
    .line 16
    iput p1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->lastSelectedPosition:I

    .line 17
    .line 18
    return-void
.end method

.method private updateCurrentSource()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getOnlineMusicSource(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->currentSource:Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method

.method private updateFragmentListDatas(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mList_Fragment:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mList_Fragment:Ljava/util/List;

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-virtual {v1, p1, v2}, Lcom/auraudio/music/tools/MenuListTool;->getFragmentList(Ljava/util/List;Landroid/view/View$OnClickListener;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mView:Lt5/B$a;

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mList_Fragment:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {p1, v0}, Lt5/B$a;->updateFragmentDatas(Ljava/util/List;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public getView(Lt5/B$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mView:Lt5/B$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->initViewPagerListener()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->registerEventbus()V

    .line 11
    .line 12
    .line 13
    invoke-static {p2}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->lastTheme:Ljava/lang/String;

    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mList_Fragment:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public initMenuListener(Ljava/util/HashMap;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/ui/widgets/MenuItemView;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f13064a

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mContext:Landroid/content/Context;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 35
    .line 36
    new-instance v1, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$LvOnClickListener;

    .line 37
    .line 38
    const-string v2, "Sony"

    .line 39
    .line 40
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mContext:Landroid/content/Context;

    .line 47
    .line 48
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const v1, 0x7f130643

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    if-eqz v0, :cond_1

    .line 64
    .line 65
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mContext:Landroid/content/Context;

    .line 66
    .line 67
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 80
    .line 81
    new-instance v1, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$LvOnClickListener;

    .line 82
    .line 83
    const-string v2, "SonyMall"

    .line 84
    .line 85
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 89
    .line 90
    .line 91
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mContext:Landroid/content/Context;

    .line 92
    .line 93
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    const v1, 0x7f130315

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    if-eqz v0, :cond_2

    .line 109
    .line 110
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mContext:Landroid/content/Context;

    .line 111
    .line 112
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 125
    .line 126
    new-instance v1, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$LvOnClickListener;

    .line 127
    .line 128
    const-string v2, "DingFan"

    .line 129
    .line 130
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 134
    .line 135
    .line 136
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mContext:Landroid/content/Context;

    .line 137
    .line 138
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    const v1, 0x7f1306ce

    .line 143
    .line 144
    .line 145
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    if-eqz v0, :cond_3

    .line 154
    .line 155
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mContext:Landroid/content/Context;

    .line 156
    .line 157
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 170
    .line 171
    new-instance v1, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$LvOnClickListener;

    .line 172
    .line 173
    const-string v2, "Tidal"

    .line 174
    .line 175
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 179
    .line 180
    .line 181
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mContext:Landroid/content/Context;

    .line 182
    .line 183
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    const v1, 0x7f130559

    .line 188
    .line 189
    .line 190
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    if-eqz v0, :cond_4

    .line 199
    .line 200
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mContext:Landroid/content/Context;

    .line 201
    .line 202
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 215
    .line 216
    new-instance v0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$LvOnClickListener;

    .line 217
    .line 218
    const-string v1, "Qobuz"

    .line 219
    .line 220
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 224
    .line 225
    .line 226
    :cond_4
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget p1, p1, LH4/D;->b:I

    const/4 v0, -0x1

    if-eq p1, v0, :cond_0

    const/16 v0, 0x16

    if-eq p1, v0, :cond_0

    return-void

    .line 2
    :cond_0
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v0, "onEvent()  update list menu list  !!!"

    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->updateDatas()V

    return-void
.end method

.method public onEvent(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 6
    const-string v0, "UPDATE_ONLINE_VIEW"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->updateDatas()V

    :cond_0
    return-void
.end method

.method public onEvent(Lw6/a;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 4
    invoke-virtual {p1}, Lw6/a;->b()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mView:Lt5/B$a;

    invoke-interface {p1}, Lt5/B$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    move-result v0

    invoke-interface {p1, v0}, Lt5/B$a;->updateSelectPosition(I)V

    :cond_0
    return-void
.end method

.method public onFragmentDestroyView()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->unregisterEventbus()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mList_Fragment:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mView:Lt5/B$a;

    .line 10
    .line 11
    invoke-interface {v0}, Lt5/B$a;->J()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 2

    .line 1
    if-nez p1, :cond_2

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mView:Lt5/B$a;

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/B$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mView:Lt5/B$a;

    .line 12
    .line 13
    invoke-interface {v0}, Lt5/B$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1, v0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setListFragmentPosition(I)V

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mList_Fragment:Ljava/util/List;

    .line 29
    .line 30
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-le v1, v0, :cond_0

    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mList_Fragment:Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    if-eqz v1, :cond_0

    .line 43
    .line 44
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mList_Fragment:Ljava/util/List;

    .line 45
    .line 46
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Landroidx/fragment/app/Fragment;

    .line 51
    .line 52
    invoke-virtual {v1, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 53
    .line 54
    .line 55
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mContext:Landroid/content/Context;

    .line 56
    .line 57
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->getOnlineMusicSource(Landroid/content/Context;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->currentSource:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-nez v1, :cond_1

    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->updateDatas()V

    .line 70
    .line 71
    .line 72
    :cond_1
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/Util;->SONY_SOURCE:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_2

    .line 79
    .line 80
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 81
    .line 82
    invoke-static {p1}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->lastTheme:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-nez v1, :cond_2

    .line 93
    .line 94
    iput-object p1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->lastTheme:Ljava/lang/String;

    .line 95
    .line 96
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mView:Lt5/B$a;

    .line 97
    .line 98
    invoke-interface {p1, v0}, Lt5/B$a;->updateSelectPosition(I)V

    .line 99
    .line 100
    .line 101
    :cond_2
    return-void
.end method

.method public updateDatas()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->mView:Lt5/B$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/B$a;->J()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$1;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter$1;-><init>(Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/MenuListTool;->getOnlineSourceMenuStringList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->updateCurrentSource()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

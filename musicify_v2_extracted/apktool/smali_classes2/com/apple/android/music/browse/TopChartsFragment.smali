.class public Lcom/apple/android/music/browse/TopChartsFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"


# static fields
.field public static final synthetic x:I


# instance fields
.field public a:Lcom/apple/android/music/common/views/Loader;

.field public b:Landroidx/recyclerview/widget/RecyclerView;

.field public c:Lcom/apple/android/music/browse/d;

.field public d:Lcom/apple/android/music/browse/TopChartViewModel;

.field public e:La8/a;

.field public f:Landroid/view/ViewStub;

.field public g:Lcom/apple/android/music/browse/c;

.field public h:LZ6/d;

.field public j:Lcom/apple/android/music/browse/q;

.field public k:Ljava/lang/String;

.field public l:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/browse/TopChartsFragment;->k:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/browse/TopChartsFragment;->l:Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final getCallback()Lcom/apple/android/music/common/I0$b;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final getMetricPage()Ljava/lang/String;
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/figarometrics/events/Event$PageType;->Genre:Lcom/apple/android/music/figarometrics/events/Event$PageType;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v0, "_"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    sget-object v0, Lcom/apple/android/music/figarometrics/events/Event$PageId;->TopCharts:Lcom/apple/android/music/figarometrics/events/Event$PageId;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/figarometrics/events/Event$PageContext;->New:Lcom/apple/android/music/figarometrics/events/Event$PageContext;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getMetricPageDetails()Ljava/util/HashMap;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/figarometrics/events/Event$PageId;->TopCharts:Lcom/apple/android/music/figarometrics/events/Event$PageId;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "grouping"

    .line 13
    .line 14
    invoke-virtual {p0, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/figarometrics/events/Event$PageId;->TopCharts:Lcom/apple/android/music/figarometrics/events/Event$PageId;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/figarometrics/events/Event$PageType;->Genre:Lcom/apple/android/music/figarometrics/events/Event$PageType;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getOptionsMenuLayout()I
    .locals 0

    .line 1
    const p0, 0x7f0f0012

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/browse/TopChartsFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    if-eqz p1, :cond_2

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string v0, "url"

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lcom/apple/android/music/browse/TopChartsFragment;->k:Ljava/lang/String;

    .line 29
    .line 30
    const-string v0, "titleOfPage"

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iput-object p1, p0, Lcom/apple/android/music/browse/TopChartsFragment;->l:Ljava/lang/String;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const-string v1, ""

    .line 50
    .line 51
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, Lcom/apple/android/music/browse/TopChartsFragment;->k:Ljava/lang/String;

    .line 56
    .line 57
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/browse/TopChartsFragment;->k:Ljava/lang/String;

    .line 58
    .line 59
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    if-nez p1, :cond_2

    .line 68
    .line 69
    const p1, 0x7f140b3a

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iput-object p1, p0, Lcom/apple/android/music/browse/TopChartsFragment;->k:Ljava/lang/String;

    .line 77
    .line 78
    :cond_2
    return-void
.end method

.method public final onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V
    .locals 5

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/browse/TopChartsFragment;->d:Lcom/apple/android/music/browse/TopChartViewModel;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/browse/TopChartViewModel;->getChartGenreList()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object p2, p0, Lcom/apple/android/music/browse/TopChartsFragment;->d:Lcom/apple/android/music/browse/TopChartViewModel;

    .line 11
    .line 12
    invoke-virtual {p2}, Lcom/apple/android/music/browse/TopChartViewModel;->getSelectedChartGenre()Lcom/apple/android/music/model/Link;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    new-instance v0, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-ge v1, v2, :cond_0

    .line 35
    .line 36
    new-instance v2, La8/a;

    .line 37
    .line 38
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    check-cast v3, Lcom/apple/android/music/model/Link;

    .line 43
    .line 44
    invoke-virtual {v3}, Lcom/apple/android/music/model/Link;->getTitle()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-direct {v2, v1, v3}, La8/a;-><init>(ILjava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const/4 v3, 0x1

    .line 52
    iput-boolean v3, v2, La8/a;->f:Z

    .line 53
    .line 54
    invoke-virtual {p2}, Lcom/apple/android/music/model/Link;->getId()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    check-cast v4, Lcom/apple/android/music/model/Link;

    .line 63
    .line 64
    invoke-virtual {v4}, Lcom/apple/android/music/model/Link;->getId()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    iput-boolean v3, v2, La8/a;->a:Z

    .line 73
    .line 74
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    add-int/lit8 v1, v1, 0x1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_0
    new-instance p1, La8/a;

    .line 81
    .line 82
    const/16 p2, -0xa

    .line 83
    .line 84
    const v1, 0x7f14058d

    .line 85
    .line 86
    .line 87
    invoke-direct {p1, p2, v1}, La8/a;-><init>(II)V

    .line 88
    .line 89
    .line 90
    iput-object p1, p0, Lcom/apple/android/music/browse/TopChartsFragment;->e:La8/a;

    .line 91
    .line 92
    iput-object v0, p1, La8/a;->c:Ljava/util/ArrayList;

    .line 93
    .line 94
    :cond_1
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 4

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    iget-object p3, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 5
    .line 6
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    iget-object p3, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 10
    .line 11
    if-eqz p3, :cond_0

    .line 12
    .line 13
    return-object p3

    .line 14
    :cond_0
    const-string p3, "top_charts"

    .line 15
    .line 16
    invoke-virtual {p0, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->pushPlayActivityFeatureName(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const p3, 0x7f0d0267

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const p2, 0x7f0a0401

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    check-cast p2, Landroid/view/ViewStub;

    .line 35
    .line 36
    iput-object p2, p0, Lcom/apple/android/music/browse/TopChartsFragment;->f:Landroid/view/ViewStub;

    .line 37
    .line 38
    const p3, 0x7f0d039b

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2, p3}, Landroid/view/ViewStub;->setLayoutResource(I)V

    .line 42
    .line 43
    .line 44
    new-instance p2, Lic/b;

    .line 45
    .line 46
    iget-object p3, p0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 47
    .line 48
    invoke-direct {p2, p3}, Lic/b;-><init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 52
    .line 53
    .line 54
    move-result-object p3

    .line 55
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const-string v2, "store"

    .line 60
    .line 61
    invoke-static {p3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const-string v2, "defaultCreationExtras"

    .line 65
    .line 66
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    new-instance v2, Lu3/d;

    .line 70
    .line 71
    invoke-direct {v2, p3, p2, v1}, Lu3/d;-><init>(Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)V

    .line 72
    .line 73
    .line 74
    const-class p2, Lcom/apple/android/music/browse/TopChartViewModel;

    .line 75
    .line 76
    invoke-static {p2}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-interface {p2}, Lvi/d;->h()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p3

    .line 84
    if-eqz p3, :cond_3

    .line 85
    .line 86
    const-string v1, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 87
    .line 88
    invoke-virtual {v1, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p3

    .line 92
    invoke-virtual {v2, p3, p2}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    check-cast p2, Lcom/apple/android/music/browse/TopChartViewModel;

    .line 97
    .line 98
    iput-object p2, p0, Lcom/apple/android/music/browse/TopChartsFragment;->d:Lcom/apple/android/music/browse/TopChartViewModel;

    .line 99
    .line 100
    iget-object p3, p0, Lcom/apple/android/music/browse/TopChartsFragment;->k:Ljava/lang/String;

    .line 101
    .line 102
    if-eqz p3, :cond_1

    .line 103
    .line 104
    iget-object v1, p0, Lcom/apple/android/music/browse/TopChartsFragment;->l:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {p2, p3, v1}, Lcom/apple/android/music/browse/TopChartViewModel;->init(Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    iget-object p2, p0, Lcom/apple/android/music/browse/TopChartsFragment;->d:Lcom/apple/android/music/browse/TopChartViewModel;

    .line 110
    .line 111
    invoke-virtual {p2}, Lcom/apple/android/music/common/StoreResponseViewModel;->reload()V

    .line 112
    .line 113
    .line 114
    :cond_1
    iget-object p2, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 115
    .line 116
    const/4 p3, 0x1

    .line 117
    if-nez p2, :cond_2

    .line 118
    .line 119
    iget-object p2, p0, Lcom/apple/android/music/browse/TopChartsFragment;->f:Landroid/view/ViewStub;

    .line 120
    .line 121
    invoke-virtual {p2}, Landroid/view/ViewStub;->inflate()Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    check-cast p2, Landroid/view/ViewGroup;

    .line 130
    .line 131
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 132
    .line 133
    const v1, 0x7f0a040b

    .line 134
    .line 135
    .line 136
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 137
    .line 138
    .line 139
    move-result-object p2

    .line 140
    check-cast p2, Lcom/apple/android/music/common/views/Loader;

    .line 141
    .line 142
    iput-object p2, p0, Lcom/apple/android/music/browse/TopChartsFragment;->a:Lcom/apple/android/music/common/views/Loader;

    .line 143
    .line 144
    iget-object p2, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 145
    .line 146
    const v1, 0x7f0a070d

    .line 147
    .line 148
    .line 149
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 154
    .line 155
    iput-object p2, p0, Lcom/apple/android/music/browse/TopChartsFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 156
    .line 157
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 158
    .line 159
    .line 160
    new-instance p2, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 161
    .line 162
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 163
    .line 164
    .line 165
    invoke-direct {p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;->v1(I)V

    .line 169
    .line 170
    .line 171
    iget-object v0, p0, Lcom/apple/android/music/browse/TopChartsFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 172
    .line 173
    invoke-virtual {v0, p2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 174
    .line 175
    .line 176
    iget-object p2, p0, Lcom/apple/android/music/browse/TopChartsFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 177
    .line 178
    new-instance v0, Lcom/apple/android/music/common/B0;

    .line 179
    .line 180
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 181
    .line 182
    .line 183
    iput-object p2, v0, Lcom/apple/android/music/common/B0;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 184
    .line 185
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-static {v1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    invoke-virtual {v1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    sput v1, Lcom/apple/android/music/common/B0;->g:I

    .line 198
    .line 199
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 200
    .line 201
    .line 202
    new-instance p2, Lcom/apple/android/music/browse/d;

    .line 203
    .line 204
    invoke-direct {p2}, Lq8/W2;-><init>()V

    .line 205
    .line 206
    .line 207
    iput-object p2, p0, Lcom/apple/android/music/browse/TopChartsFragment;->c:Lcom/apple/android/music/browse/d;

    .line 208
    .line 209
    :cond_2
    new-instance p2, Lcom/apple/android/music/browse/c;

    .line 210
    .line 211
    invoke-direct {p2}, Lcom/apple/android/music/common/x;-><init>()V

    .line 212
    .line 213
    .line 214
    new-instance v0, Llc/c;

    .line 215
    .line 216
    invoke-direct {v0}, Lcom/apple/android/music/common/x;-><init>()V

    .line 217
    .line 218
    .line 219
    iput-object v0, p2, Lcom/apple/android/music/browse/c;->c:Llc/c;

    .line 220
    .line 221
    iput-object p2, p0, Lcom/apple/android/music/browse/TopChartsFragment;->g:Lcom/apple/android/music/browse/c;

    .line 222
    .line 223
    new-instance p2, LZ6/d;

    .line 224
    .line 225
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    iget-object v1, p0, Lcom/apple/android/music/browse/TopChartsFragment;->g:Lcom/apple/android/music/browse/c;

    .line 230
    .line 231
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getScrollStateHolder()Lcom/apple/android/music/common/views/l0;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    const/4 v3, 0x0

    .line 236
    invoke-direct {p2, v0, v3, v1, v2}, LZ6/d;-><init>(Landroid/content/Context;LZ6/f;Lcom/apple/android/music/common/x;Lcom/apple/android/music/common/views/l0;)V

    .line 237
    .line 238
    .line 239
    iput-object p2, p0, Lcom/apple/android/music/browse/TopChartsFragment;->h:LZ6/d;

    .line 240
    .line 241
    iget-object v0, p0, Lcom/apple/android/music/browse/TopChartsFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 242
    .line 243
    invoke-virtual {v0, p2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p0, p3}, Landroidx/fragment/app/o;->setHasOptionsMenu(Z)V

    .line 247
    .line 248
    .line 249
    return-object p1

    .line 250
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 251
    .line 252
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 253
    .line 254
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    throw p0
.end method

.method public final onDestroyView()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/browse/TopChartsFragment;->j:Lcom/apple/android/music/browse/q;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/browse/TopChartsFragment;->f:Landroid/view/ViewStub;

    .line 8
    .line 9
    return-void
.end method

.method public final onDetach()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onDetach()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 6
    .line 7
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 4

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0a0081

    .line 6
    .line 7
    .line 8
    if-ne v0, v1, :cond_2

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance v1, La8/a;

    .line 24
    .line 25
    const v2, 0x7f140938

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const/16 v3, 0x3e9

    .line 33
    .line 34
    invoke-direct {v1, v3, v2}, La8/a;-><init>(ILjava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-interface {v1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_0

    .line 53
    .line 54
    new-instance v1, La8/a;

    .line 55
    .line 56
    const v2, 0x7f140135

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    const/16 v3, 0x3ea

    .line 64
    .line 65
    invoke-direct {v1, v3, v2}, La8/a;-><init>(ILjava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/browse/TopChartsFragment;->e:La8/a;

    .line 72
    .line 73
    if-eqz v1, :cond_1

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/browse/TopChartsFragment;->e:La8/a;

    .line 79
    .line 80
    iget-object v1, v1, La8/a;->c:Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_1

    .line 91
    .line 92
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    check-cast v2, La8/a;

    .line 97
    .line 98
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    new-instance v2, Lcom/apple/android/music/browse/TopChartsFragment$a;

    .line 107
    .line 108
    invoke-direct {v2, p0}, Lcom/apple/android/music/browse/TopChartsFragment$a;-><init>(Lcom/apple/android/music/browse/TopChartsFragment;)V

    .line 109
    .line 110
    .line 111
    invoke-static {v1, p1, v0, v2}, La8/b;->a(Landroid/content/Context;Landroid/view/View;Ljava/util/ArrayList;La8/d$a;)V

    .line 112
    .line 113
    .line 114
    const/4 p0, 0x0

    .line 115
    return p0

    .line 116
    :cond_2
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 117
    .line 118
    .line 119
    move-result p0

    .line 120
    return p0
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/browse/TopChartsFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-static {p1, p2, v0, v1}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->d(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;Z)V

    .line 20
    .line 21
    .line 22
    sget-object p1, Lcom/apple/android/music/browse/m;->a:Lcom/apple/android/music/browse/m;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    const p2, 0x7f0a0156

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Leightbitlab/com/blurview/BlurTarget;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 p1, 0x0

    .line 41
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    if-eqz p2, :cond_1

    .line 46
    .line 47
    const v0, 0x7f0a03f4

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    check-cast p2, Landroidx/compose/ui/platform/ComposeView;

    .line 55
    .line 56
    if-eqz p2, :cond_1

    .line 57
    .line 58
    sget-object v0, Lp1/i1$c;->a:Lp1/i1$c;

    .line 59
    .line 60
    invoke-virtual {p2, v0}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 61
    .line 62
    .line 63
    new-instance v0, Lcom/apple/android/music/browse/p;

    .line 64
    .line 65
    invoke-direct {v0, p1, p0}, Lcom/apple/android/music/browse/p;-><init>(Leightbitlab/com/blurview/BlurTarget;Lcom/apple/android/music/browse/TopChartsFragment;)V

    .line 66
    .line 67
    .line 68
    new-instance p1, LH0/h;

    .line 69
    .line 70
    const v2, -0x37c3ec8c

    .line 71
    .line 72
    .line 73
    invoke-direct {p1, v2, v0, v1}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p2, p1}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 77
    .line 78
    .line 79
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/browse/TopChartsFragment;->d:Lcom/apple/android/music/browse/TopChartViewModel;

    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    new-instance v0, Lcom/apple/android/music/browse/TopChartsFragment$1;

    .line 90
    .line 91
    invoke-direct {v0, p0}, Lcom/apple/android/music/browse/TopChartsFragment$1;-><init>(Lcom/apple/android/music/browse/TopChartsFragment;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method public final reload()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/browse/TopChartsFragment;->d:Lcom/apple/android/music/browse/TopChartViewModel;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->initLoadContent()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/browse/TopChartsFragment;->d:Lcom/apple/android/music/browse/TopChartViewModel;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->reload()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final scrollToTop()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/browse/TopChartsFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->u0(I)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

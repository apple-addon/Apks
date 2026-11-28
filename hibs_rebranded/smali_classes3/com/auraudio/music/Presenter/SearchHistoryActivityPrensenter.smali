.class public Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/T;


# static fields
.field public static final EXTRA_SEARCH_TYPE:Ljava/lang/String; = "extra_search_type"

.field public static final TYPE_DINGFAN:I = 0x6

.field public static final TYPE_LOCAL:I = 0x1

.field public static final TYPE_ONLINE_QOBUZ:I = 0x3

.field public static final TYPE_ONLINE_SONY_DOWN:I = 0x5

.field public static final TYPE_ONLINE_SONY_STEAM:I = 0x4

.field public static final TYPE_ONLINE_TIDAL:I = 0x2


# instance fields
.field mActivity:Landroid/app/Activity;

.field mContext:Landroid/content/Context;

.field mList_SearchRecord:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field mSearchMessage:LH4/h;

.field mSearchType:I

.field mView:Lt5/T$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mSearchType:I

    .line 6
    .line 7
    return-void
.end method

.method private isHibyLink()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "HIBYLINK_OPEN_STATE"

    .line 16
    .line 17
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mContext:Landroid/content/Context;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    :cond_0
    const/4 v3, 0x1

    .line 27
    :cond_1
    return v3
.end method

.method private search(Ljava/lang/String;)V
    .locals 5

    .line 1
    new-instance v0, LH4/h;

    .line 2
    .line 3
    const/16 v1, 0xd

    .line 4
    .line 5
    invoke-direct {v0, v1, v1, p1}, LH4/h;-><init>(IILjava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mSearchMessage:LH4/h;

    .line 9
    .line 10
    iget v1, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mSearchType:I

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x5

    .line 14
    if-ne v1, v3, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, v2}, LH4/h;->g(Z)V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mSearchMessage:LH4/h;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mActivity:Landroid/app/Activity;

    .line 29
    .line 30
    invoke-static {v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0, p1}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->addRecord(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->isHibyLink()Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-nez p1, :cond_1

    .line 42
    .line 43
    iget p1, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mSearchType:I

    .line 44
    .line 45
    const/4 v0, 0x2

    .line 46
    if-ne p1, v0, :cond_1

    .line 47
    .line 48
    new-instance p1, Landroid/content/Intent;

    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mActivity:Landroid/app/Activity;

    .line 51
    .line 52
    const-class v1, Lcom/auraudio/music/onlinesource/tidal/TidalSearchActivity;

    .line 53
    .line 54
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->isHibyLink()Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-nez p1, :cond_2

    .line 63
    .line 64
    iget p1, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mSearchType:I

    .line 65
    .line 66
    const/4 v0, 0x3

    .line 67
    if-ne p1, v0, :cond_2

    .line 68
    .line 69
    new-instance p1, Landroid/content/Intent;

    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mActivity:Landroid/app/Activity;

    .line 72
    .line 73
    const-class v1, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;

    .line 74
    .line 75
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_2
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->isHibyLink()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    const-string v0, "isStream"

    .line 84
    .line 85
    const-class v1, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;

    .line 86
    .line 87
    if-nez p1, :cond_3

    .line 88
    .line 89
    iget p1, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mSearchType:I

    .line 90
    .line 91
    const/4 v4, 0x4

    .line 92
    if-ne p1, v4, :cond_3

    .line 93
    .line 94
    new-instance p1, Landroid/content/Intent;

    .line 95
    .line 96
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mActivity:Landroid/app/Activity;

    .line 97
    .line 98
    invoke-direct {p1, v2, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 99
    .line 100
    .line 101
    const/4 v1, 0x1

    .line 102
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_3
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->isHibyLink()Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-nez p1, :cond_4

    .line 111
    .line 112
    iget p1, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mSearchType:I

    .line 113
    .line 114
    if-ne p1, v3, :cond_4

    .line 115
    .line 116
    new-instance p1, Landroid/content/Intent;

    .line 117
    .line 118
    iget-object v3, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mActivity:Landroid/app/Activity;

    .line 119
    .line 120
    invoke-direct {p1, v3, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_4
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->isHibyLink()Z

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    if-nez p1, :cond_5

    .line 132
    .line 133
    iget p1, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mSearchType:I

    .line 134
    .line 135
    const/4 v0, 0x6

    .line 136
    if-ne p1, v0, :cond_5

    .line 137
    .line 138
    new-instance p1, Landroid/content/Intent;

    .line 139
    .line 140
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mActivity:Landroid/app/Activity;

    .line 141
    .line 142
    const-class v1, Lcom/auraudio/music/dingfang/HiFiSearchActivity;

    .line 143
    .line 144
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 145
    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_5
    new-instance p1, Landroid/content/Intent;

    .line 149
    .line 150
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mActivity:Landroid/app/Activity;

    .line 151
    .line 152
    const-class v1, Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;

    .line 153
    .line 154
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 155
    .line 156
    .line 157
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mActivity:Landroid/app/Activity;

    .line 158
    .line 159
    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 160
    .line 161
    .line 162
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mActivity:Landroid/app/Activity;

    .line 163
    .line 164
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 165
    .line 166
    .line 167
    return-void
.end method


# virtual methods
.method public filterString(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/Presenter/SearchSongActivityPresenter;->stringFilter(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public onClickSearchButton()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mView:Lt5/T$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/T$a;->getSearchString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->search(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onClickSearchHistoryCleanButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->cleanHistoryRecord()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->onResume()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onClickSingerClassifyButton(I)V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_4

    .line 10
    .line 11
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    const/4 v0, 0x6

    .line 23
    const/4 v1, 0x1

    .line 24
    if-ne p1, v0, :cond_1

    .line 25
    .line 26
    new-instance p1, Landroid/content/Intent;

    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mActivity:Landroid/app/Activity;

    .line 29
    .line 30
    const-class v2, Lcom/auraudio/music/dingfang/OnlineSingerClassify;

    .line 31
    .line 32
    invoke-direct {p1, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mActivity:Landroid/app/Activity;

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 38
    .line 39
    .line 40
    invoke-static {}, Lcom/auraudio/music/tools/StatisticTool;->getInStance()Lcom/auraudio/music/tools/StatisticTool;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const-string v0, "artistcategory"

    .line 45
    .line 46
    invoke-virtual {p1, v0, v1, v1}, Lcom/auraudio/music/tools/StatisticTool;->recordOnlineVisitStatistics(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const/4 v0, 0x2

    .line 51
    const/4 v2, 0x3

    .line 52
    const-string v3, "genres"

    .line 53
    .line 54
    if-ne p1, v0, :cond_2

    .line 55
    .line 56
    new-instance p1, Landroid/content/Intent;

    .line 57
    .line 58
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mActivity:Landroid/app/Activity;

    .line 59
    .line 60
    const-class v4, Lcom/auraudio/music/onlinesource/tidal/TidalGenresClassify;

    .line 61
    .line 62
    invoke-direct {p1, v0, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mActivity:Landroid/app/Activity;

    .line 66
    .line 67
    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 68
    .line 69
    .line 70
    invoke-static {}, Lcom/auraudio/music/tools/StatisticTool;->getInStance()Lcom/auraudio/music/tools/StatisticTool;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p1, v3, v2, v1}, Lcom/auraudio/music/tools/StatisticTool;->recordOnlineVisitStatistics(Ljava/lang/String;II)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    if-ne p1, v2, :cond_3

    .line 79
    .line 80
    new-instance p1, Landroid/content/Intent;

    .line 81
    .line 82
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mActivity:Landroid/app/Activity;

    .line 83
    .line 84
    const-class v2, Lcom/auraudio/music/onlinesource/qobuz/QobuzGenresClassify;

    .line 85
    .line 86
    invoke-direct {p1, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mActivity:Landroid/app/Activity;

    .line 90
    .line 91
    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 92
    .line 93
    .line 94
    invoke-static {}, Lcom/auraudio/music/tools/StatisticTool;->getInStance()Lcom/auraudio/music/tools/StatisticTool;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    const/4 v0, 0x4

    .line 99
    invoke-virtual {p1, v3, v0, v1}, Lcom/auraudio/music/tools/StatisticTool;->recordOnlineVisitStatistics(Ljava/lang/String;II)V

    .line 100
    .line 101
    .line 102
    :cond_3
    :goto_0
    return-void

    .line 103
    :cond_4
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mContext:Landroid/content/Context;

    .line 104
    .line 105
    const v0, 0x7f130309

    .line 106
    .line 107
    .line 108
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 109
    .line 110
    .line 111
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mSearchMessage:LH4/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mSearchMessage:LH4/h;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->removeStickyEvent(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mSearchMessage:LH4/h;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mActivity:Landroid/app/Activity;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->onDestory()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public onItemClick(Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mList_SearchRecord:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->search(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->getSearchHistoryRecord()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mList_SearchRecord:Ljava/util/List;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mView:Lt5/T$a;

    .line 14
    .line 15
    invoke-interface {v1, v0}, Lt5/T$a;->c(Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public setView(Lt5/T$a;Landroid/app/Activity;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mView:Lt5/T$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string p2, "extra_search_type"

    .line 12
    .line 13
    iget v0, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mSearchType:I

    .line 14
    .line 15
    invoke-virtual {p1, p2, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iput p1, p0, Lcom/auraudio/music/Presenter/SearchHistoryActivityPrensenter;->mSearchType:I

    .line 20
    .line 21
    return-void
.end method

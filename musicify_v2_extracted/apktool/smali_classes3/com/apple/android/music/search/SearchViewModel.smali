.class public Lcom/apple/android/music/search/SearchViewModel;
.super Lcom/apple/android/music/common/StoreResponseViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/apple/android/music/common/StoreResponseViewModel<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final TAG:Ljava/lang/String;

.field public citations:[Lcom/apple/android/music/mediaapi/models/internals/Citation;

.field private currentQueryTermLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field hintResponse:Lcom/apple/android/music/model/SearchHintPageResponse;

.field private hintTerm:Ljava/lang/String;

.field public isLoading:Z

.field private isMusicAddedMode:Z

.field protected lastHintSearchTerm:Ljava/lang/String;

.field protected lastSearchedTerm:Ljava/lang/String;

.field public links:[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

.field private mSearchCloseButtonClicked:Ljava/lang/Boolean;

.field private mShowKeyboardAutomatically:Ljava/lang/Boolean;

.field private mTypingTerm:Ljava/lang/String;

.field private newSearchTerm:Ljava/lang/String;

.field public queryContext:Lcom/apple/android/music/mediaapi/models/QueryContext;

.field private queryTerm:Ljava/lang/String;

.field searchType:LDa/a$a;

.field private showDataEmpty:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/StoreResponseViewModel;-><init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    .line 2
    .line 3
    .line 4
    const-string p1, "SearchViewModel"

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/search/SearchViewModel;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-boolean p1, p0, Lcom/apple/android/music/search/SearchViewModel;->isLoading:Z

    .line 10
    .line 11
    iput-boolean p1, p0, Lcom/apple/android/music/search/SearchViewModel;->showDataEmpty:Z

    .line 12
    .line 13
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 14
    .line 15
    iput-object p1, p0, Lcom/apple/android/music/search/SearchViewModel;->mShowKeyboardAutomatically:Ljava/lang/Boolean;

    .line 16
    .line 17
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/search/SearchViewModel;->mSearchCloseButtonClicked:Ljava/lang/Boolean;

    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    iput-object p1, p0, Lcom/apple/android/music/search/SearchViewModel;->citations:[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 23
    .line 24
    iput-object p1, p0, Lcom/apple/android/music/search/SearchViewModel;->links:[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

    .line 25
    .line 26
    iput-object p1, p0, Lcom/apple/android/music/search/SearchViewModel;->queryContext:Lcom/apple/android/music/mediaapi/models/QueryContext;

    .line 27
    .line 28
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 29
    .line 30
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lcom/apple/android/music/search/SearchViewModel;->currentQueryTermLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 34
    .line 35
    const-string p0, ""

    .line 36
    .line 37
    invoke-virtual {p1, p0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public changeIntoHintState(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/SearchViewModel;->hintTerm:Ljava/lang/String;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search/SearchViewModel;->queryTerm:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public changeIntoInitialState()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/search/SearchViewModel;->queryTerm:Ljava/lang/String;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/apple/android/music/search/SearchViewModel;->hintTerm:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public changeIntoQueryState(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/SearchViewModel;->queryTerm:Ljava/lang/String;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search/SearchViewModel;->hintTerm:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public getCurrentQueryTerm()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/SearchViewModel;->currentQueryTermLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getHintResponse()Lcom/apple/android/music/model/SearchHintPageResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/SearchViewModel;->hintResponse:Lcom/apple/android/music/model/SearchHintPageResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public getHintTerm()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/SearchViewModel;->hintTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLastHintSearchTerm()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/SearchViewModel;->lastHintSearchTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLastSearchedTerm()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/SearchViewModel;->lastSearchedTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getNewSearchTerm()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/SearchViewModel;->newSearchTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getQueryTerm()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/SearchViewModel;->queryTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSearchType()LDa/a$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/SearchViewModel;->searchType:LDa/a$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public getShowSearchKeyboardAutomatically()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/SearchViewModel;->mShowKeyboardAutomatically:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTypingTerm()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/SearchViewModel;->mTypingTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public isAddMusicMode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/search/SearchViewModel;->isMusicAddedMode:Z

    .line 2
    .line 3
    return p0
.end method

.method public isSearchCloseButtonClicked()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/SearchViewModel;->mSearchCloseButtonClicked:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public setAddMusicMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/search/SearchViewModel;->isMusicAddedMode:Z

    .line 2
    .line 3
    return-void
.end method

.method public setCurrentQueryTerm(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/SearchViewModel;->currentQueryTermLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setNewSearchTerm(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/SearchViewModel;->newSearchTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSearchCloseButtonClicked(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/SearchViewModel;->mSearchCloseButtonClicked:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setSearchType(LDa/a$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/SearchViewModel;->searchType:LDa/a$a;

    .line 2
    .line 3
    return-void
.end method

.method public setShowDataEmpty(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/search/SearchViewModel;->showDataEmpty:Z

    .line 2
    .line 3
    return-void
.end method

.method public setShowSearchKeyboardAutomatically(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/SearchViewModel;->mShowKeyboardAutomatically:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setTypingTerm(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/SearchViewModel;->mTypingTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public showDataEmpty()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/search/SearchViewModel;->showDataEmpty:Z

    .line 2
    .line 3
    return p0
.end method

.class public final Lcom/apple/android/music/search/Search2PageResultsViewModel$j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/search/Search2PageResultsViewModel;->registerSearchResultsListener(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/search/Search2PageResultsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/search/Search2PageResultsViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$j;->a:Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getSearchSessionType()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getSearchSectionType()Lz9/f;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$j;->a:Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 21
    .line 22
    const/4 p2, 0x0

    .line 23
    invoke-virtual {p0, p2}, Lcom/apple/android/music/search/Search2ViewModel;->setForceRequery(Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getError()Lcom/apple/android/music/mediaapi/models/Error;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    if-eqz p2, :cond_0

    .line 31
    .line 32
    invoke-static {p0}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->access$notifyError(Lcom/apple/android/music/search/Search2PageResultsViewModel;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-static {p0, p1}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->access$maybeUpdateLocalCache(Lcom/apple/android/music/search/Search2PageResultsViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p0, p1}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->access$notifyResults(Lcom/apple/android/music/search/Search2PageResultsViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0
.end method

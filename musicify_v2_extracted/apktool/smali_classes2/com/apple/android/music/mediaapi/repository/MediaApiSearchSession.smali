.class public interface abstract Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession$DefaultImpls;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008f\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008H&\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ=\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\u0008\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0011H&\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J?\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0011H&\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH&\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001bH&\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH&\u00a2\u0006\u0004\u0008\u001f\u0010\u001aJ\u0017\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0 H&\u00a2\u0006\u0004\u0008\"\u0010#J\u0015\u0010$\u001a\u0008\u0012\u0004\u0012\u00020!0 H&\u00a2\u0006\u0004\u0008$\u0010#J\u0015\u0010%\u001a\u0008\u0012\u0004\u0012\u00020!0 H&\u00a2\u0006\u0004\u0008%\u0010#J\u0015\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020&0 H&\u00a2\u0006\u0004\u0008\'\u0010#J\u000f\u0010(\u001a\u00020\nH&\u00a2\u0006\u0004\u0008(\u0010\u001a\u00a8\u0006)"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;",
        "",
        "",
        "currentSearchQueryPattern",
        "()Ljava/lang/String;",
        "searchTerm",
        "LN6/g;",
        "mediaLibraryQueryParams",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
        "entityType",
        "",
        "searchLibrary",
        "(Ljava/lang/String;LN6/g;Lcom/apple/android/medialibrary/library/MediaLibrary$e;)V",
        "Lz9/f;",
        "sectionType",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;",
        "catalogueType",
        "",
        "queryParams",
        "searchCatalogue",
        "(Ljava/lang/String;Lz9/f;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Ljava/util/Map;)V",
        "storeQueryParams",
        "socialQueryParams",
        "searchStoreWithSocial",
        "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V",
        "getRecentlySearched",
        "()V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "mediaEntity",
        "addRecentlySearched",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "clearRecentlySearched",
        "LQj/n0;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
        "searchRecentlySearchedSharedFlow",
        "()LQj/n0;",
        "searchResultsResponseSharedFlow",
        "searchResultsLoadMoreResponseSharedFlow",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;",
        "searchResultsHintsResponseSharedFlow",
        "cancelAllSearches",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# virtual methods
.method public abstract addRecentlySearched(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
.end method

.method public abstract cancelAllSearches()V
.end method

.method public abstract clearRecentlySearched()V
.end method

.method public abstract currentSearchQueryPattern()Ljava/lang/String;
.end method

.method public abstract getRecentlySearched()V
.end method

.method public abstract searchCatalogue(Ljava/lang/String;Lz9/f;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Ljava/util/Map;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lz9/f;",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract searchLibrary(Ljava/lang/String;LN6/g;Lcom/apple/android/medialibrary/library/MediaLibrary$e;)V
.end method

.method public abstract searchRecentlySearchedSharedFlow()LQj/n0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/n0<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            ">;"
        }
    .end annotation
.end method

.method public abstract searchResultsHintsResponseSharedFlow()LQj/n0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/n0<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;",
            ">;"
        }
    .end annotation
.end method

.method public abstract searchResultsLoadMoreResponseSharedFlow()LQj/n0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/n0<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            ">;"
        }
    .end annotation
.end method

.method public abstract searchResultsResponseSharedFlow()LQj/n0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/n0<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            ">;"
        }
    .end annotation
.end method

.method public abstract searchStoreWithSocial(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

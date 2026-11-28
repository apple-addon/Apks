package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J?\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0011H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH&¢\u0006\u0004\b\u001f\u0010\u001aJ\u0017\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0 H&¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00020!0 H&¢\u0006\u0004\b$\u0010#J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020!0 H&¢\u0006\u0004\b%\u0010#J\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020&0 H&¢\u0006\u0004\b'\u0010#J\u000f\u0010(\u001a\u00020\nH&¢\u0006\u0004\b(\u0010\u001a¨\u0006)"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "", "", "currentSearchQueryPattern", "()Ljava/lang/String;", "searchTerm", "LN6/g;", "mediaLibraryQueryParams", "Lcom/apple/android/medialibrary/library/MediaLibrary$e;", "entityType", "", "searchLibrary", "(Ljava/lang/String;LN6/g;Lcom/apple/android/medialibrary/library/MediaLibrary$e;)V", "Lz9/f;", "sectionType", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;", "catalogueType", "", "queryParams", "searchCatalogue", "(Ljava/lang/String;Lz9/f;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Ljava/util/Map;)V", "storeQueryParams", "socialQueryParams", "searchStoreWithSocial", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "getRecentlySearched", "()V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "addRecentlySearched", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "clearRecentlySearched", "LQj/n0;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "searchRecentlySearchedSharedFlow", "()LQj/n0;", "searchResultsResponseSharedFlow", "searchResultsLoadMoreResponseSharedFlow", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;", "searchResultsHintsResponseSharedFlow", "cancelAllSearches", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface MediaApiSearchSession {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void searchCatalogue$default(com.apple.android.music.mediaapi.repository.MediaApiSearchSession r0, java.lang.String r1, p515z9.f r2, com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE r3, java.util.Map r4, int r5, java.lang.Object r6) {
                if (r6 != 0) goto Lf
                r5 = r5 & 8
                if (r5 == 0) goto Lb
                F.a r4 = new F.a
                r4.<init>()
            Lb:
                r0.searchCatalogue(r1, r2, r3, r4)
                return
            Lf:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: searchCatalogue"
                r0.<init>(r1)
                throw r0
        }

        public static /* synthetic */ void searchLibrary$default(com.apple.android.music.mediaapi.repository.MediaApiSearchSession r0, java.lang.String r1, N6.g r2, com.apple.android.medialibrary.library.MediaLibrary.e r3, int r4, java.lang.Object r5) {
                if (r5 != 0) goto Lc
                r4 = r4 & 4
                if (r4 == 0) goto L8
                com.apple.android.medialibrary.library.MediaLibrary$e r3 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeUnknown
            L8:
                r0.searchLibrary(r1, r2, r3)
                return
            Lc:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: searchLibrary"
                r0.<init>(r1)
                throw r0
        }
    }

    void addRecentlySearched(com.apple.android.music.mediaapi.models.MediaEntity r1);

    void cancelAllSearches();

    void clearRecentlySearched();

    java.lang.String currentSearchQueryPattern();

    void getRecentlySearched();

    void searchCatalogue(java.lang.String r1, p515z9.f r2, com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE r3, java.util.Map<java.lang.String, java.lang.String> r4);

    void searchLibrary(java.lang.String r1, N6.g r2, com.apple.android.medialibrary.library.MediaLibrary.e r3);

    Qj.n0<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> searchRecentlySearchedSharedFlow();

    Qj.n0<com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse> searchResultsHintsResponseSharedFlow();

    Qj.n0<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> searchResultsLoadMoreResponseSharedFlow();

    Qj.n0<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> searchResultsResponseSharedFlow();

    void searchStoreWithSocial(java.lang.String r1, java.util.Map<java.lang.String, java.lang.String> r2, java.util.Map<java.lang.String, java.lang.String> r3);
}

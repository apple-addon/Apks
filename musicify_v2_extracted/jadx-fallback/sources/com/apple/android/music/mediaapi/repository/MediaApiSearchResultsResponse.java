package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 T2\u00020\u0001:\u0002UTB\u0007¢\u0006\u0004\b\u0002\u0010\u0003Bq\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0002\u0010\u0019J'\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0001¢\u0006\u0004\b \u0010!R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010#\u0012\u0004\b(\u0010\u0003\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010)\u0012\u0004\b.\u0010\u0003\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000b\u0010/\u0012\u0004\b4\u0010\u0003\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\r\u00105\u0012\u0004\b:\u0010\u0003\u001a\u0004\b6\u00107\"\u0004\b8\u00109R*\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000f\u0010;\u0012\u0004\b@\u0010\u0003\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R5\u0010\u0012\u001a\u000f\u0012\t\u0012\u00070\u0011¢\u0006\u0002\bA\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0012\u0010B\u0012\u0004\bG\u0010\u0003\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR(\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0014\u0010H\u0012\u0004\bM\u0010\u0003\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR*\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0016\u0010N\u0012\u0004\bS\u0010\u0003\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010R¨\u0006V"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "results", "Lcom/apple/android/music/mediaapi/models/Error;", "error", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "searchSessionType", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;", "searchSessionCatalogueType", "", "searchTerm", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "recentlySearchedList", "Lz9/f;", "searchSectionType", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;Lcom/apple/android/music/mediaapi/models/Error;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Ljava/lang/String;Ljava/util/List;Lz9/f;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "getResults", "()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "setResults", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;)V", "getResults$annotations", "Lcom/apple/android/music/mediaapi/models/Error;", "getError", "()Lcom/apple/android/music/mediaapi/models/Error;", "setError", "(Lcom/apple/android/music/mediaapi/models/Error;)V", "getError$annotations", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "getSearchSessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "setSearchSessionType", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;)V", "getSearchSessionType$annotations", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;", "getSearchSessionCatalogueType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;", "setSearchSessionCatalogueType", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;)V", "getSearchSessionCatalogueType$annotations", "Ljava/lang/String;", "getSearchTerm", "()Ljava/lang/String;", "setSearchTerm", "(Ljava/lang/String;)V", "getSearchTerm$annotations", "Lbk/e;", "Ljava/util/List;", "getRecentlySearchedList", "()Ljava/util/List;", "setRecentlySearchedList", "(Ljava/util/List;)V", "getRecentlySearchedList$annotations", "Lz9/f;", "getSearchSectionType", "()Lz9/f;", "setSearchSectionType", "(Lz9/f;)V", "getSearchSectionType$annotations", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "getMeta", "()Lcom/apple/android/music/mediaapi/models/internals/Meta;", "setMeta", "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V", "getMeta$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class MediaApiSearchResultsResponse {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse.Companion Companion = null;
    private com.apple.android.music.mediaapi.models.Error error;
    private com.apple.android.music.mediaapi.models.internals.Meta meta;
    private java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> recentlySearchedList;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse results;
    private p515z9.f searchSectionType;
    private com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE searchSessionCatalogueType;
    private com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType searchSessionType;
    private java.lang.String searchTerm;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse$$serializer r0 = com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse$Companion r0 = new com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse.Companion = r0
            java.lang.String r0 = "com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType"
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType[] r2 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.values()
            fk.y r0 = L0.a.k(r0, r2)
            com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE$Companion r2 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.Companion
            bk.c r2 = r2.serializer()
            fk.e r3 = new fk.e
            com.apple.android.music.mediaapi.models.MediaEntity$Companion r4 = com.apple.android.music.mediaapi.models.MediaEntity.Companion
            bk.c r4 = r4.serializer()
            r3.<init>(r4)
            z9.f$a r4 = p515z9.f.Companion
            bk.c r4 = r4.serializer()
            r5 = 8
            bk.c[] r5 = new p044bk.c[r5]
            r6 = 0
            r5[r6] = r1
            r6 = 1
            r5[r6] = r1
            r6 = 2
            r5[r6] = r0
            r0 = 3
            r5[r0] = r2
            r0 = 4
            r5[r0] = r1
            r0 = 5
            r5[r0] = r3
            r0 = 6
            r5[r0] = r4
            r0 = 7
            r5[r0] = r1
            com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse.$childSerializers = r5
            return
    }

    public MediaApiSearchResultsResponse() {
            r1 = this;
            r1.<init>()
            z9.f r0 = p515z9.f.NONE
            r1.searchSectionType = r0
            return
    }

    public /* synthetic */ MediaApiSearchResultsResponse(int r2, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r3, com.apple.android.music.mediaapi.models.Error r4, com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType r5, com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE r6, java.lang.String r7, java.util.List r8, p515z9.f r9, com.apple.android.music.mediaapi.models.internals.Meta r10, fk.k0 r11) {
            r1 = this;
            r1.<init>()
            r11 = r2 & 1
            r0 = 0
            if (r11 != 0) goto Lb
            r1.results = r0
            goto Ld
        Lb:
            r1.results = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.error = r0
            goto L16
        L14:
            r1.error = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L1d
            r1.searchSessionType = r0
            goto L1f
        L1d:
            r1.searchSessionType = r5
        L1f:
            r3 = r2 & 8
            if (r3 != 0) goto L26
            r1.searchSessionCatalogueType = r0
            goto L28
        L26:
            r1.searchSessionCatalogueType = r6
        L28:
            r3 = r2 & 16
            if (r3 != 0) goto L2f
            r1.searchTerm = r0
            goto L31
        L2f:
            r1.searchTerm = r7
        L31:
            r3 = r2 & 32
            if (r3 != 0) goto L38
            r1.recentlySearchedList = r0
            goto L3a
        L38:
            r1.recentlySearchedList = r8
        L3a:
            r3 = r2 & 64
            if (r3 != 0) goto L43
            z9.f r3 = p515z9.f.NONE
            r1.searchSectionType = r3
            goto L45
        L43:
            r1.searchSectionType = r9
        L45:
            r2 = r2 & 128(0x80, float:1.8E-43)
            if (r2 != 0) goto L4c
            r1.meta = r0
            return
        L4c:
            r1.meta = r10
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse.$childSerializers
            return r0
    }

    public static /* synthetic */ void getError$annotations() {
            return
    }

    public static /* synthetic */ void getMeta$annotations() {
            return
    }

    public static /* synthetic */ void getRecentlySearchedList$annotations() {
            return
    }

    public static /* synthetic */ void getResults$annotations() {
            return
    }

    public static /* synthetic */ void getSearchSectionType$annotations() {
            return
    }

    public static /* synthetic */ void getSearchSessionCatalogueType$annotations() {
            return
    }

    public static /* synthetic */ void getSearchSessionType$annotations() {
            return
    }

    public static /* synthetic */ void getSearchTerm$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1 = r4.results
            if (r1 == 0) goto L15
        Ld:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$$serializer r1 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r4.results
            r3 = 0
            r5.Z(r6, r3, r1, r2)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            com.apple.android.music.mediaapi.models.Error r1 = r4.error
            if (r1 == 0) goto L28
        L20:
            com.apple.android.music.mediaapi.models.Error$$serializer r1 = com.apple.android.music.mediaapi.models.Error$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.Error r2 = r4.error
            r3 = 1
            r5.Z(r6, r3, r1, r2)
        L28:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L2f
            goto L33
        L2f:
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r1 = r4.searchSessionType
            if (r1 == 0) goto L3b
        L33:
            r1 = 2
            r2 = r0[r1]
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r3 = r4.searchSessionType
            r5.Z(r6, r1, r2, r3)
        L3b:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L42
            goto L46
        L42:
            com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r1 = r4.searchSessionCatalogueType
            if (r1 == 0) goto L4e
        L46:
            r1 = 3
            r2 = r0[r1]
            com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r3 = r4.searchSessionCatalogueType
            r5.Z(r6, r1, r2, r3)
        L4e:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L55
            goto L59
        L55:
            java.lang.String r1 = r4.searchTerm
            if (r1 == 0) goto L61
        L59:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.searchTerm
            r3 = 4
            r5.Z(r6, r3, r1, r2)
        L61:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L68
            goto L6c
        L68:
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1 = r4.recentlySearchedList
            if (r1 == 0) goto L74
        L6c:
            r1 = 5
            r2 = r0[r1]
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r3 = r4.recentlySearchedList
            r5.Z(r6, r1, r2, r3)
        L74:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L7b
            goto L81
        L7b:
            z9.f r1 = r4.searchSectionType
            z9.f r2 = p515z9.f.NONE
            if (r1 == r2) goto L89
        L81:
            r1 = 6
            r0 = r0[r1]
            z9.f r2 = r4.searchSectionType
            r5.v(r6, r1, r0, r2)
        L89:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L90
            goto L94
        L90:
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r4.meta
            if (r0 == 0) goto L9c
        L94:
            com.apple.android.music.mediaapi.models.internals.Meta$$serializer r0 = com.apple.android.music.mediaapi.models.internals.Meta$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.Meta r4 = r4.meta
            r1 = 7
            r5.Z(r6, r1, r0, r4)
        L9c:
            return
    }

    public final com.apple.android.music.mediaapi.models.Error getError() {
            r0 = this;
            com.apple.android.music.mediaapi.models.Error r0 = r0.error
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Meta getMeta() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r0.meta
            return r0
    }

    public final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> getRecentlySearchedList() {
            r0 = this;
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.recentlySearchedList
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse getResults() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r0 = r0.results
            return r0
    }

    public final p515z9.f getSearchSectionType() {
            r0 = this;
            z9.f r0 = r0.searchSectionType
            return r0
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE getSearchSessionCatalogueType() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r0 = r0.searchSessionCatalogueType
            return r0
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType getSearchSessionType() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r0 = r0.searchSessionType
            return r0
    }

    public final java.lang.String getSearchTerm() {
            r0 = this;
            java.lang.String r0 = r0.searchTerm
            return r0
    }

    public final void setError(com.apple.android.music.mediaapi.models.Error r1) {
            r0 = this;
            r0.error = r1
            return
    }

    public final void setMeta(com.apple.android.music.mediaapi.models.internals.Meta r1) {
            r0 = this;
            r0.meta = r1
            return
    }

    public final void setRecentlySearchedList(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1) {
            r0 = this;
            r0.recentlySearchedList = r1
            return
    }

    public final void setResults(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1) {
            r0 = this;
            r0.results = r1
            return
    }

    public final void setSearchSectionType(p515z9.f r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.searchSectionType = r2
            return
    }

    public final void setSearchSessionCatalogueType(com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE r1) {
            r0 = this;
            r0.searchSessionCatalogueType = r1
            return
    }

    public final void setSearchSessionType(com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType r1) {
            r0 = this;
            r0.searchSessionType = r1
            return
    }

    public final void setSearchTerm(java.lang.String r1) {
            r0 = this;
            r0.searchTerm = r1
            return
    }
}

package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/Search2Utils;", "", "<init>", "()V", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Search2Utils {
    public static final com.apple.android.music.mediaapi.repository.Search2Utils.Companion Companion = null;
    private static final java.lang.String TAG = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ4\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00110\u00142\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J?\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001c0\u00112\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00110\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ$\u0010!\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0086@¢\u0006\u0004\b!\u0010\"J*\u0010$\u001a\u0004\u0018\u00010\u00042\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0086@¢\u0006\u0004\b$\u0010%R\u001c\u0010(\u001a\n '*\u0004\u0018\u00010&0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;", "", "<init>", "()V", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "libraryResponse", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "searchResultsResponse", "", "", "mergeStrategy", "mergeSearchResponses", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "searchSection", "parseSearchSection", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entities", "", "Lcom/apple/android/medialibrary/library/MediaLibrary$e;", "LM6/d;", "createEntityTypeBuckets", "(Ljava/util/List;)Ljava/util/Map;", "entityTypeToItemInfo", "LNj/G;", "scope", "LNj/N;", "createDeferredQueriesPerType", "(Ljava/util/Map;LNj/G;)Ljava/util/List;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "searchResults", "mergeStoreResultsWithLibrary", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mediaEntityList", "queryEntitiesInLibrary", "(Ljava/util/List;LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static final /* synthetic */ java.lang.Object access$mergeSearchResponses(com.apple.android.music.mediaapi.repository.Search2Utils.Companion r0, com.apple.android.music.mediaapi.repository.MediaApiResponse r1, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2, java.util.Set r3, kotlin.coroutines.Continuation r4) {
                java.lang.Object r0 = r0.mergeSearchResponses(r1, r2, r3, r4)
                return r0
        }

        public static final /* synthetic */ java.lang.Object access$parseSearchSection(com.apple.android.music.mediaapi.repository.Search2Utils.Companion r0, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1, com.apple.android.music.mediaapi.repository.MediaApiResponse r2, java.util.Set r3, kotlin.coroutines.Continuation r4) {
                java.lang.Object r0 = r0.parseSearchSection(r1, r2, r3, r4)
                return r0
        }

        private final java.util.List<Nj.N<com.apple.android.music.mediaapi.repository.MediaApiResponse>> createDeferredQueriesPerType(java.util.Map<com.apple.android.medialibrary.library.MediaLibrary.e, ? extends java.util.List<? extends M6.d>> r2, Nj.G r3) {
                r1 = this;
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.Set r2 = r2.entrySet()
                java.util.Iterator r2 = r2.iterator()
            Ld:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L27
                java.lang.Object r0 = r2.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r0 = r0.getValue()
                java.util.List r0 = (java.util.List) r0
                Nj.O r0 = C9.C1012e.d(r3, r0)
                r1.add(r0)
                goto Ld
            L27:
                return r1
        }

        private final java.util.Map<com.apple.android.medialibrary.library.MediaLibrary.e, java.util.List<M6.d>> createEntityTypeBuckets(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r4) {
                r3 = this;
                java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
                r3.<init>()
                java.lang.Iterable r4 = (java.lang.Iterable) r4
                java.util.Iterator r4 = r4.iterator()
            Lb:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L3f
                java.lang.Object r0 = r4.next()
                com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
                M6.d r0 = C9.G.t(r0)
                if (r0 == 0) goto Lb
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = r0.c()
                com.apple.android.medialibrary.library.MediaLibrary$e r2 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeUnknown
                if (r1 == r2) goto Lb
                boolean r2 = r3.containsKey(r1)
                if (r2 != 0) goto L33
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                r3.put(r1, r2)
            L33:
                java.lang.Object r1 = r3.get(r1)
                java.util.List r1 = (java.util.List) r1
                if (r1 == 0) goto Lb
                r1.add(r0)
                goto Lb
            L3f:
                return r3
        }

        private final java.lang.Object mergeSearchResponses(com.apple.android.music.mediaapi.repository.MediaApiResponse r6, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r7, java.util.Set<java.lang.Integer> r8, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.internals.SearchResultsResponse> r9) {
                r5 = this;
                boolean r0 = r9 instanceof com.apple.android.music.mediaapi.repository.Search2Utils$Companion$mergeSearchResponses$1
                if (r0 == 0) goto L13
                r0 = r9
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion$mergeSearchResponses$1 r0 = (com.apple.android.music.mediaapi.repository.Search2Utils$Companion$mergeSearchResponses$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion$mergeSearchResponses$1 r0 = new com.apple.android.music.mediaapi.repository.Search2Utils$Companion$mergeSearchResponses$1
                r0.<init>(r5, r9)
            L18:
                java.lang.Object r9 = r0.result
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 0
                switch(r2) {
                    case 0: goto Lec;
                    case 1: goto Lcd;
                    case 2: goto Lb4;
                    case 3: goto L9b;
                    case 4: goto L82;
                    case 5: goto L69;
                    case 6: goto L50;
                    case 7: goto L37;
                    case 8: goto L2a;
                    default: goto L22;
                }
            L22:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L2a:
                java.lang.Object r5 = r0.L$1
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r5 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse) r5
                java.lang.Object r6 = r0.L$0
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r6 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse) r6
                p020ai.r.b(r9)
                goto L220
            L37:
                java.lang.Object r5 = r0.L$4
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r5 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse) r5
                java.lang.Object r6 = r0.L$3
                java.util.Set r6 = (java.util.Set) r6
                java.lang.Object r7 = r0.L$2
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r7 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse) r7
                java.lang.Object r8 = r0.L$1
                com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
                java.lang.Object r2 = r0.L$0
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion r2 = (com.apple.android.music.mediaapi.repository.Search2Utils.Companion) r2
                p020ai.r.b(r9)
                goto L1fd
            L50:
                java.lang.Object r5 = r0.L$4
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r5 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse) r5
                java.lang.Object r6 = r0.L$3
                java.util.Set r6 = (java.util.Set) r6
                java.lang.Object r7 = r0.L$2
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r7 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse) r7
                java.lang.Object r8 = r0.L$1
                com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
                java.lang.Object r2 = r0.L$0
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion r2 = (com.apple.android.music.mediaapi.repository.Search2Utils.Companion) r2
                p020ai.r.b(r9)
                goto L1dc
            L69:
                java.lang.Object r5 = r0.L$4
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r5 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse) r5
                java.lang.Object r6 = r0.L$3
                java.util.Set r6 = (java.util.Set) r6
                java.lang.Object r7 = r0.L$2
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r7 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse) r7
                java.lang.Object r8 = r0.L$1
                com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
                java.lang.Object r2 = r0.L$0
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion r2 = (com.apple.android.music.mediaapi.repository.Search2Utils.Companion) r2
                p020ai.r.b(r9)
                goto L1bb
            L82:
                java.lang.Object r5 = r0.L$4
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r5 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse) r5
                java.lang.Object r6 = r0.L$3
                java.util.Set r6 = (java.util.Set) r6
                java.lang.Object r7 = r0.L$2
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r7 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse) r7
                java.lang.Object r8 = r0.L$1
                com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
                java.lang.Object r2 = r0.L$0
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion r2 = (com.apple.android.music.mediaapi.repository.Search2Utils.Companion) r2
                p020ai.r.b(r9)
                goto L19a
            L9b:
                java.lang.Object r5 = r0.L$4
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r5 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse) r5
                java.lang.Object r6 = r0.L$3
                java.util.Set r6 = (java.util.Set) r6
                java.lang.Object r7 = r0.L$2
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r7 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse) r7
                java.lang.Object r8 = r0.L$1
                com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
                java.lang.Object r2 = r0.L$0
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion r2 = (com.apple.android.music.mediaapi.repository.Search2Utils.Companion) r2
                p020ai.r.b(r9)
                goto L178
            Lb4:
                java.lang.Object r5 = r0.L$4
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r5 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse) r5
                java.lang.Object r6 = r0.L$3
                java.util.Set r6 = (java.util.Set) r6
                java.lang.Object r7 = r0.L$2
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r7 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse) r7
                java.lang.Object r8 = r0.L$1
                com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
                java.lang.Object r2 = r0.L$0
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion r2 = (com.apple.android.music.mediaapi.repository.Search2Utils.Companion) r2
                p020ai.r.b(r9)
                goto L156
            Lcd:
                java.lang.Object r5 = r0.L$4
                r7 = r5
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r7 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse) r7
                java.lang.Object r5 = r0.L$3
                r8 = r5
                java.util.Set r8 = (java.util.Set) r8
                java.lang.Object r5 = r0.L$2
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r5 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse) r5
                java.lang.Object r6 = r0.L$1
                com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r6
                java.lang.Object r2 = r0.L$0
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion r2 = (com.apple.android.music.mediaapi.repository.Search2Utils.Companion) r2
                p020ai.r.b(r9)
                r4 = r8
                r8 = r5
                r5 = r2
                r2 = r9
                r9 = r4
                goto L12f
            Lec:
                p020ai.r.b(r9)
                if (r6 != 0) goto Lf2
                return r7
            Lf2:
                if (r7 != 0) goto Lf5
                return r3
            Lf5:
                java.util.Map r9 = r6.getIdsToIndex()
                if (r9 != 0) goto L110
                C9.G.n(r6)
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                java.util.Map r9 = r6.getIdsToIndex()
                if (r9 == 0) goto L110
                int r9 = r9.size()
                java.lang.Integer r2 = new java.lang.Integer
                r2.<init>(r9)
            L110:
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r9 = r7.getMusic_video()
                r0.L$0 = r5
                r0.L$1 = r6
                r0.L$2 = r7
                r0.L$3 = r8
                r0.L$4 = r7
                r2 = 1
                r0.label = r2
                java.lang.Object r9 = r5.parseSearchSection(r9, r6, r8, r0)
                if (r9 != r1) goto L12c
                goto L21d
            L12c:
                r2 = r9
                r9 = r8
                r8 = r7
            L12f:
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r2
                r7.setMusic_video(r2)
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r7 = r8.getTop()
                r0.L$0 = r5
                r0.L$1 = r6
                r0.L$2 = r8
                r0.L$3 = r9
                r0.L$4 = r8
                r2 = 2
                r0.label = r2
                java.lang.Object r7 = r5.parseSearchSection(r7, r6, r9, r0)
                if (r7 != r1) goto L150
                goto L21d
            L150:
                r2 = r5
                r5 = r8
                r8 = r6
                r6 = r9
                r9 = r7
                r7 = r5
            L156:
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r9 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r9
                r5.setTop(r9)
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r5 = r7.getTv_movies()
                r0.L$0 = r2
                r0.L$1 = r8
                r0.L$2 = r7
                r0.L$3 = r6
                r0.L$4 = r7
                r9 = 3
                r0.label = r9
                java.lang.Object r9 = r2.parseSearchSection(r5, r8, r6, r0)
                if (r9 != r1) goto L177
                goto L21d
            L177:
                r5 = r7
            L178:
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r9 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r9
                r5.setTv_movies(r9)
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r5 = r7.getEpisode()
                r0.L$0 = r2
                r0.L$1 = r8
                r0.L$2 = r7
                r0.L$3 = r6
                r0.L$4 = r7
                r9 = 4
                r0.label = r9
                java.lang.Object r9 = r2.parseSearchSection(r5, r8, r6, r0)
                if (r9 != r1) goto L199
                goto L21d
            L199:
                r5 = r7
            L19a:
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r9 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r9
                r5.setEpisode(r9)
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r5 = r7.getSong()
                r0.L$0 = r2
                r0.L$1 = r8
                r0.L$2 = r7
                r0.L$3 = r6
                r0.L$4 = r7
                r9 = 5
                r0.label = r9
                java.lang.Object r9 = r2.parseSearchSection(r5, r8, r6, r0)
                if (r9 != r1) goto L1ba
                goto L21d
            L1ba:
                r5 = r7
            L1bb:
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r9 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r9
                r5.setSong(r9)
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r5 = r7.getPlaylist()
                r0.L$0 = r2
                r0.L$1 = r8
                r0.L$2 = r7
                r0.L$3 = r6
                r0.L$4 = r7
                r9 = 6
                r0.label = r9
                java.lang.Object r9 = r2.parseSearchSection(r5, r8, r6, r0)
                if (r9 != r1) goto L1db
                goto L21d
            L1db:
                r5 = r7
            L1dc:
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r9 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r9
                r5.setPlaylist(r9)
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r5 = r7.getAlbum()
                r0.L$0 = r2
                r0.L$1 = r8
                r0.L$2 = r7
                r0.L$3 = r6
                r0.L$4 = r7
                r9 = 7
                r0.label = r9
                java.lang.Object r9 = r2.parseSearchSection(r5, r8, r6, r0)
                if (r9 != r1) goto L1fc
                goto L21d
            L1fc:
                r5 = r7
            L1fd:
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r9 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r9
                r5.setAlbum(r9)
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r5 = r7.getArtist()
                r0.L$0 = r7
                r0.L$1 = r7
                r0.L$2 = r3
                r0.L$3 = r3
                r0.L$4 = r3
                r9 = 8
                r0.label = r9
                java.lang.Object r9 = r2.parseSearchSection(r5, r8, r6, r0)
                if (r9 != r1) goto L21e
            L21d:
                return r1
            L21e:
                r5 = r7
                r6 = r5
            L220:
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r9 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r9
                r5.setArtist(r9)
                return r6
        }

        private final java.lang.Object parseSearchSection(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r10, com.apple.android.music.mediaapi.repository.MediaApiResponse r11, java.util.Set<java.lang.Integer> r12, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse> r13) {
                r9 = this;
                boolean r0 = r13 instanceof com.apple.android.music.mediaapi.repository.Search2Utils$Companion$parseSearchSection$1
                if (r0 == 0) goto L13
                r0 = r13
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion$parseSearchSection$1 r0 = (com.apple.android.music.mediaapi.repository.Search2Utils$Companion$parseSearchSection$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion$parseSearchSection$1 r0 = new com.apple.android.music.mediaapi.repository.Search2Utils$Companion$parseSearchSection$1
                r0.<init>(r9, r13)
            L18:
                java.lang.Object r9 = r0.result
                fi.a r13 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r0.label
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L47
                if (r1 != r3) goto L3f
                int r10 = r0.I$0
                java.lang.Object r11 = r0.L$4
                java.util.Iterator r11 = (java.util.Iterator) r11
                java.lang.Object r12 = r0.L$3
                java.util.List r12 = (java.util.List) r12
                java.lang.Object r1 = r0.L$2
                java.util.Set r1 = (java.util.Set) r1
                java.lang.Object r4 = r0.L$1
                com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4
                java.lang.Object r5 = r0.L$0
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r5 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse) r5
                p020ai.r.b(r9)
                goto L123
            L3f:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L47:
                p020ai.r.b(r9)
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                if (r10 == 0) goto L52
                r10.getGroupId()
            L52:
                C9.G.m(r10)
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                if (r10 == 0) goto L69
                java.util.Map r9 = r10.getIdsToIndex()
                if (r9 == 0) goto L69
                int r9 = r9.size()
                java.lang.Integer r1 = new java.lang.Integer
                r1.<init>(r9)
            L69:
                if (r10 == 0) goto L78
                java.util.List r9 = r10.getData()
                if (r9 == 0) goto L78
                java.util.Collection r9 = (java.util.Collection) r9
                java.util.ArrayList r9 = p042bi.v.O0(r9)
                goto L79
            L78:
                r9 = r2
            L79:
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                if (r11 == 0) goto L8d
                java.util.Map r1 = r11.getIdsToIndex()
                if (r1 == 0) goto L8d
                int r1 = r1.size()
                java.lang.Integer r4 = new java.lang.Integer
                r4.<init>(r1)
            L8d:
                if (r10 == 0) goto L15e
                java.util.Map r1 = r10.getIdsToIndex()
                if (r1 == 0) goto L15e
                java.util.Set r1 = r1.entrySet()
                java.util.Iterator r1 = r1.iterator()
                r8 = r12
                r12 = r9
                r9 = r11
                r11 = r1
                r1 = r0
                r0 = r8
            La3:
                boolean r4 = r11.hasNext()
                if (r4 == 0) goto L15d
                java.lang.Object r4 = r11.next()
                java.util.Map$Entry r4 = (java.util.Map.Entry) r4
                java.lang.Object r5 = r4.getKey()
                java.lang.String r5 = (java.lang.String) r5
                java.lang.Object r6 = r4.getValue()
                java.lang.Number r6 = (java.lang.Number) r6
                int r6 = r6.intValue()
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                if (r9 == 0) goto Ldb
                java.util.Map r7 = r9.getIdsToIndex()
                if (r7 == 0) goto Ldb
                java.lang.Object r7 = r7.get(r5)
                java.util.Set r7 = (java.util.Set) r7
                if (r7 == 0) goto Ldb
                java.lang.Iterable r7 = (java.lang.Iterable) r7
                java.lang.Object r7 = p042bi.v.a0(r7)
                java.lang.Integer r7 = (java.lang.Integer) r7
                goto Ldc
            Ldb:
                r7 = r2
            Ldc:
                if (r7 == 0) goto L142
                com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r9.getData()
                if (r5 == 0) goto Leb
                int r7 = r7.intValue()
                r5 = r5[r7]
                goto Lec
            Leb:
                r5 = r2
            Lec:
                java.util.List r7 = r10.getData()
                if (r7 == 0) goto L103
                java.lang.Object r4 = r4.getValue()
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                java.lang.Object r4 = r7.get(r4)
                com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
                goto L104
            L103:
                r4 = r2
            L104:
                r1.L$0 = r10
                r1.L$1 = r9
                r1.L$2 = r0
                r1.L$3 = r12
                r1.L$4 = r11
                r1.I$0 = r6
                r1.label = r3
                bi.z r7 = p042bi.z.f36260a
                java.io.Serializable r4 = C9.E.d(r4, r5, r0, r7, r1)
                if (r4 != r13) goto L11b
                return r13
            L11b:
                r5 = r4
                r4 = r9
                r9 = r5
                r5 = r1
                r1 = r0
                r0 = r5
                r5 = r10
                r10 = r6
            L123:
                com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
                if (r9 == 0) goto L13b
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r9.getLibraryAttributes()
                if (r6 == 0) goto L133
                r6.getInMyLibrary()
            L133:
                if (r12 == 0) goto L13b
                java.lang.Object r9 = r12.set(r10, r9)
                com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            L13b:
                r9 = r1
                r1 = r0
                r0 = r9
                r9 = r4
                r10 = r5
                goto La3
            L142:
                java.lang.String r4 = com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                java.lang.String r7 = "parseSearchSection() could not find id: "
                r6.<init>(r7)
                r6.append(r5)
                java.lang.String r5 = r6.toString()
                int r4 = android.util.Log.e(r4, r5)
                Nj.K.c(r4)
                goto La3
            L15d:
                r9 = r12
            L15e:
                if (r9 == 0) goto L16d
                r11 = r9
                java.util.Collection r11 = (java.util.Collection) r11
                boolean r11 = r11.isEmpty()
                r11 = r11 ^ r3
                if (r11 != r3) goto L16d
                r10.setData(r9)
            L16d:
                return r10
        }

        public final java.lang.Object mergeStoreResultsWithLibrary(com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r9, Nj.G r10, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> r11) {
                r8 = this;
                boolean r0 = r11 instanceof com.apple.android.music.mediaapi.repository.Search2Utils$Companion$mergeStoreResultsWithLibrary$1
                if (r0 == 0) goto L13
                r0 = r11
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion$mergeStoreResultsWithLibrary$1 r0 = (com.apple.android.music.mediaapi.repository.Search2Utils$Companion$mergeStoreResultsWithLibrary$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion$mergeStoreResultsWithLibrary$1 r0 = new com.apple.android.music.mediaapi.repository.Search2Utils$Companion$mergeStoreResultsWithLibrary$1
                r0.<init>(r8, r11)
            L18:
                java.lang.Object r11 = r0.result
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 2
                r4 = 0
                r5 = 1
                if (r2 == 0) goto L46
                if (r2 == r5) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r8 = r0.L$0
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r8
                p020ai.r.b(r11)
                goto L2c9
            L30:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L38:
                java.lang.Object r8 = r0.L$1
                r9 = r8
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r9 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r9
                java.lang.Object r8 = r0.L$0
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion r8 = (com.apple.android.music.mediaapi.repository.Search2Utils.Companion) r8
                p020ai.r.b(r11)
                goto L28e
            L46:
                p020ai.r.b(r11)
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                com.apple.android.medialibrary.library.MediaLibrary r11 = com.apple.android.medialibrary.library.a.d0()
                if (r11 == 0) goto L2d4
                com.apple.android.medialibrary.library.a r11 = (com.apple.android.medialibrary.library.a) r11
                boolean r11 = r11.r()
                if (r11 != 0) goto L5c
                goto L2d4
            L5c:
                java.util.LinkedHashSet r11 = new java.util.LinkedHashSet
                r11.<init>()
                if (r9 == 0) goto La6
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r9.getResults()
                if (r2 == 0) goto La6
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getTop()
                if (r2 == 0) goto La6
                java.util.List r2 = r2.getData()
                if (r2 == 0) goto La6
                java.util.Collection r2 = (java.util.Collection) r2
                boolean r2 = r2.isEmpty()
                r2 = r2 ^ r5
                if (r2 != r5) goto La6
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r9.getResults()
                if (r2 == 0) goto L8f
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getTop()
                if (r2 == 0) goto L8f
                java.util.List r2 = r2.getData()
                goto L90
            L8f:
                r2 = r4
            L90:
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                if (r2 == 0) goto L9e
                int r6 = r2.size()
                java.lang.Integer r7 = new java.lang.Integer
                r7.<init>(r6)
            L9e:
                kotlin.jvm.internal.l.d(r2)
                java.util.Collection r2 = (java.util.Collection) r2
                r11.addAll(r2)
            La6:
                if (r9 == 0) goto Leb
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r9.getResults()
                if (r2 == 0) goto Leb
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getSong()
                if (r2 == 0) goto Leb
                java.util.List r2 = r2.getData()
                if (r2 == 0) goto Leb
                java.util.Collection r2 = (java.util.Collection) r2
                boolean r2 = r2.isEmpty()
                r2 = r2 ^ r5
                if (r2 != r5) goto Leb
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r9.getResults()
                if (r2 == 0) goto Ld4
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getSong()
                if (r2 == 0) goto Ld4
                java.util.List r2 = r2.getData()
                goto Ld5
            Ld4:
                r2 = r4
            Ld5:
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                if (r2 == 0) goto Le3
                int r6 = r2.size()
                java.lang.Integer r7 = new java.lang.Integer
                r7.<init>(r6)
            Le3:
                kotlin.jvm.internal.l.d(r2)
                java.util.Collection r2 = (java.util.Collection) r2
                r11.addAll(r2)
            Leb:
                if (r9 == 0) goto L130
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r9.getResults()
                if (r2 == 0) goto L130
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getTv_movies()
                if (r2 == 0) goto L130
                java.util.List r2 = r2.getData()
                if (r2 == 0) goto L130
                java.util.Collection r2 = (java.util.Collection) r2
                boolean r2 = r2.isEmpty()
                r2 = r2 ^ r5
                if (r2 != r5) goto L130
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r9.getResults()
                if (r2 == 0) goto L119
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getTv_movies()
                if (r2 == 0) goto L119
                java.util.List r2 = r2.getData()
                goto L11a
            L119:
                r2 = r4
            L11a:
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                if (r2 == 0) goto L128
                int r6 = r2.size()
                java.lang.Integer r7 = new java.lang.Integer
                r7.<init>(r6)
            L128:
                kotlin.jvm.internal.l.d(r2)
                java.util.Collection r2 = (java.util.Collection) r2
                r11.addAll(r2)
            L130:
                if (r9 == 0) goto L175
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r9.getResults()
                if (r2 == 0) goto L175
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getMusic_video()
                if (r2 == 0) goto L175
                java.util.List r2 = r2.getData()
                if (r2 == 0) goto L175
                java.util.Collection r2 = (java.util.Collection) r2
                boolean r2 = r2.isEmpty()
                r2 = r2 ^ r5
                if (r2 != r5) goto L175
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r9.getResults()
                if (r2 == 0) goto L15e
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getMusic_video()
                if (r2 == 0) goto L15e
                java.util.List r2 = r2.getData()
                goto L15f
            L15e:
                r2 = r4
            L15f:
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                if (r2 == 0) goto L16d
                int r6 = r2.size()
                java.lang.Integer r7 = new java.lang.Integer
                r7.<init>(r6)
            L16d:
                kotlin.jvm.internal.l.d(r2)
                java.util.Collection r2 = (java.util.Collection) r2
                r11.addAll(r2)
            L175:
                if (r9 == 0) goto L1ba
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r9.getResults()
                if (r2 == 0) goto L1ba
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getEpisode()
                if (r2 == 0) goto L1ba
                java.util.List r2 = r2.getData()
                if (r2 == 0) goto L1ba
                java.util.Collection r2 = (java.util.Collection) r2
                boolean r2 = r2.isEmpty()
                r2 = r2 ^ r5
                if (r2 != r5) goto L1ba
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r9.getResults()
                if (r2 == 0) goto L1a3
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getEpisode()
                if (r2 == 0) goto L1a3
                java.util.List r2 = r2.getData()
                goto L1a4
            L1a3:
                r2 = r4
            L1a4:
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                if (r2 == 0) goto L1b2
                int r6 = r2.size()
                java.lang.Integer r7 = new java.lang.Integer
                r7.<init>(r6)
            L1b2:
                kotlin.jvm.internal.l.d(r2)
                java.util.Collection r2 = (java.util.Collection) r2
                r11.addAll(r2)
            L1ba:
                if (r9 == 0) goto L1f1
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r9.getResults()
                if (r2 == 0) goto L1f1
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getPlaylist()
                if (r2 == 0) goto L1f1
                java.util.List r2 = r2.getData()
                if (r2 == 0) goto L1f1
                java.util.Collection r2 = (java.util.Collection) r2
                boolean r2 = r2.isEmpty()
                r2 = r2 ^ r5
                if (r2 != r5) goto L1f1
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r9.getResults()
                if (r2 == 0) goto L1e8
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getPlaylist()
                if (r2 == 0) goto L1e8
                java.util.List r2 = r2.getData()
                goto L1e9
            L1e8:
                r2 = r4
            L1e9:
                kotlin.jvm.internal.l.d(r2)
                java.util.Collection r2 = (java.util.Collection) r2
                r11.addAll(r2)
            L1f1:
                if (r9 == 0) goto L204
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r9.getResults()
                if (r2 == 0) goto L204
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getAlbum()
                if (r2 == 0) goto L204
                java.util.List r2 = r2.getData()
                goto L205
            L204:
                r2 = r4
            L205:
                java.util.Collection r2 = (java.util.Collection) r2
                if (r2 == 0) goto L23a
                boolean r2 = r2.isEmpty()
                if (r2 == 0) goto L210
                goto L23a
            L210:
                if (r9 == 0) goto L223
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r9.getResults()
                if (r2 == 0) goto L223
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getAlbum()
                if (r2 == 0) goto L223
                java.util.List r2 = r2.getData()
                goto L224
            L223:
                r2 = r4
            L224:
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                if (r2 == 0) goto L232
                int r6 = r2.size()
                java.lang.Integer r7 = new java.lang.Integer
                r7.<init>(r6)
            L232:
                kotlin.jvm.internal.l.d(r2)
                java.util.Collection r2 = (java.util.Collection) r2
                r11.addAll(r2)
            L23a:
                if (r9 == 0) goto L271
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r9.getResults()
                if (r2 == 0) goto L271
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getArtist()
                if (r2 == 0) goto L271
                java.util.List r2 = r2.getData()
                if (r2 == 0) goto L271
                java.util.Collection r2 = (java.util.Collection) r2
                boolean r2 = r2.isEmpty()
                r2 = r2 ^ r5
                if (r2 != r5) goto L271
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r9.getResults()
                if (r2 == 0) goto L268
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getArtist()
                if (r2 == 0) goto L268
                java.util.List r2 = r2.getData()
                goto L269
            L268:
                r2 = r4
            L269:
                kotlin.jvm.internal.l.d(r2)
                java.util.Collection r2 = (java.util.Collection) r2
                r11.addAll(r2)
            L271:
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                r11.size()
                boolean r2 = r11.isEmpty()
                if (r2 != 0) goto L2d3
                java.util.List r11 = p042bi.v.M0(r11)
                r0.L$0 = r8
                r0.L$1 = r9
                r0.label = r5
                java.lang.Object r11 = r8.queryEntitiesInLibrary(r11, r10, r0)
                if (r11 != r1) goto L28e
                goto L2c7
            L28e:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r11 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r11
                if (r11 == 0) goto L29e
                com.apple.android.music.mediaapi.models.MediaEntity[] r10 = r11.getData()
                if (r10 == 0) goto L29e
                int r10 = r10.length
                java.lang.Integer r2 = new java.lang.Integer
                r2.<init>(r10)
            L29e:
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                if (r9 == 0) goto L2a8
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r10 = r9.getResults()
                goto L2a9
            L2a8:
                r10 = r4
            L2a9:
                java.lang.Integer r2 = new java.lang.Integer
                r2.<init>(r5)
                java.lang.Integer r5 = new java.lang.Integer
                r5.<init>(r3)
                java.lang.Integer[] r2 = new java.lang.Integer[]{r2, r5}
                java.util.Set r2 = p042bi.n.q0(r2)
                r0.L$0 = r9
                r0.L$1 = r4
                r0.label = r3
                java.lang.Object r11 = r8.mergeSearchResponses(r11, r10, r2, r0)
                if (r11 != r1) goto L2c8
            L2c7:
                return r1
            L2c8:
                r8 = r9
            L2c9:
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r11 = (com.apple.android.music.mediaapi.models.internals.SearchResultsResponse) r11
                if (r11 == 0) goto L2d2
                if (r8 == 0) goto L2d2
                r8.setResults(r11)
            L2d2:
                return r8
            L2d3:
                return r9
            L2d4:
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                return r9
        }

        public final java.lang.Object queryEntitiesInLibrary(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r6, Nj.G r7, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r8) {
                r5 = this;
                boolean r0 = r8 instanceof com.apple.android.music.mediaapi.repository.Search2Utils$Companion$queryEntitiesInLibrary$1
                if (r0 == 0) goto L13
                r0 = r8
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion$queryEntitiesInLibrary$1 r0 = (com.apple.android.music.mediaapi.repository.Search2Utils$Companion$queryEntitiesInLibrary$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion$queryEntitiesInLibrary$1 r0 = new com.apple.android.music.mediaapi.repository.Search2Utils$Companion$queryEntitiesInLibrary$1
                r0.<init>(r5, r8)
            L18:
                java.lang.Object r8 = r0.result
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L2f
                if (r2 != r3) goto L27
                p020ai.r.b(r8)
                goto L60
            L27:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L2f:
                p020ai.r.b(r8)
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                r6.size()
                boolean r8 = r6.isEmpty()
                r2 = 0
                if (r8 == 0) goto L40
                return r2
            L40:
                com.apple.android.medialibrary.library.MediaLibrary r8 = com.apple.android.medialibrary.library.a.d0()
                if (r8 == 0) goto L75
                r4 = r8
                com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
                boolean r4 = r4.r()
                if (r4 != r3) goto L75
                java.util.Map r6 = r5.createEntityTypeBuckets(r6)
                java.util.List r5 = r5.createDeferredQueriesPerType(r6, r7)
                r0.label = r3
                java.lang.Object r8 = C9.E.b(r5, r0)
                if (r8 != r1) goto L60
                return r1
            L60:
                r2 = r8
                com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r2
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                if (r2 == 0) goto L83
                com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r2.getData()
                if (r5 == 0) goto L83
                int r5 = r5.length
                java.lang.Integer r6 = new java.lang.Integer
                r6.<init>(r5)
                goto L83
            L75:
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                if (r8 == 0) goto L7f
                com.apple.android.medialibrary.library.a r8 = (com.apple.android.medialibrary.library.a) r8
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r5 = r8.f37779h
                goto L80
            L7f:
                r5 = r2
            L80:
                java.util.Objects.toString(r5)
            L83:
                com.apple.android.music.mediaapi.repository.Search2Utils.access$getTAG$cp()
                if (r2 == 0) goto L94
                com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r2.getData()
                if (r5 == 0) goto L94
                int r5 = r5.length
                java.lang.Integer r6 = new java.lang.Integer
                r6.<init>(r5)
            L94:
                java.util.Objects.toString(r2)
                return r2
        }
    }

    static {
            com.apple.android.music.mediaapi.repository.Search2Utils$Companion r0 = new com.apple.android.music.mediaapi.repository.Search2Utils$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.repository.Search2Utils.Companion = r0
            java.lang.String r0 = "Search2Utils"
            com.apple.android.music.mediaapi.repository.Search2Utils.TAG = r0
            return
    }

    public Search2Utils() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.mediaapi.repository.Search2Utils.TAG
            return r0
    }
}

package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\rJ\"\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\"\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/apple/android/music/profiles/CuratorViewModel;", "Lcom/apple/android/music/profiles/GenericProfileViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "", "fetchAppleCuratorGrouping", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getCuratorIDFromLibrary", "LM6/d;", "itemInfo", "", "withQueryResults", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "queryLibraryEntityMetadata", "(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/profiles/GenericProfileViewModel$a;", "requestProfileType", "getPageResponse", "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "Lcom/apple/android/music/profiles/d0;", "createProfileHeaderData", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/profiles/d0;", "", "Lcom/apple/android/music/profiles/o0;", "extractShelves", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;", "LNj/r0;", "curatorPageRequestJob", "LNj/r0;", "", "params", "Ljava/util/Map;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CuratorViewModel extends com.apple.android.music.profiles.GenericProfileViewModel {
    public static final int $stable = 8;
    private Nj.InterfaceC1721r0 curatorPageRequestJob;
    private final java.util.Map<java.lang.String, java.lang.String> params;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.CuratorViewModel", f = "CuratorViewModel.kt", l = {124}, m = "fetchAppleCuratorGrouping")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.profiles.CuratorViewModel f47566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f47567b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f47568c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.CuratorViewModel f47569d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f47570e;

        public a(com.apple.android.music.profiles.CuratorViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles.CuratorViewModel.a> r2) {
                r0 = this;
                r0.f47569d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f47568c = r2
                int r2 = r1.f47570e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f47570e = r2
                com.apple.android.music.profiles.CuratorViewModel r2 = r1.f47569d
                java.lang.Object r1 = com.apple.android.music.profiles.CuratorViewModel.access$fetchAppleCuratorGrouping(r2, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends kotlin.jvm.internal.C5267k implements p308oi.l<com.apple.android.music.mediaapi.models.internals.Artwork, java.lang.Boolean> {
        @Override // p308oi.l
        public final java.lang.Boolean invoke(com.apple.android.music.mediaapi.models.internals.Artwork r1) {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.Artwork r1 = (com.apple.android.music.mediaapi.models.internals.Artwork) r1
                java.lang.Object r0 = r0.receiver
                com.apple.android.music.profiles.CuratorViewModel r0 = (com.apple.android.music.profiles.CuratorViewModel) r0
                boolean r0 = r0.isHeroImageDark(r1)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.CuratorViewModel", f = "CuratorViewModel.kt", l = {222}, m = "getCuratorIDFromLibrary")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.profiles.CuratorViewModel f47571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f47572b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.CuratorViewModel f47573c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f47574d;

        public c(com.apple.android.music.profiles.CuratorViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles.CuratorViewModel.c> r2) {
                r0 = this;
                r0.f47573c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f47572b = r2
                int r2 = r1.f47574d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f47574d = r2
                com.apple.android.music.profiles.CuratorViewModel r2 = r1.f47573c
                java.lang.Object r1 = com.apple.android.music.profiles.CuratorViewModel.access$getCuratorIDFromLibrary(r2, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.CuratorViewModel$getPageResponse$2", f = "CuratorViewModel.kt", l = {64, 98}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.mediaapi.repository.MediaApiRepository f47575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f47576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f47577c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.CuratorViewModel f47578d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.GenericProfileViewModel.a f47579e;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.profiles.CuratorViewModel f47580a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.profiles.GenericProfileViewModel.a f47581b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Nj.G f47582c;

            public a(com.apple.android.music.profiles.CuratorViewModel r1, com.apple.android.music.profiles.GenericProfileViewModel.a r2, Nj.G r3) {
                    r0 = this;
                    r0.<init>()
                    r0.f47580a = r1
                    r0.f47581b = r2
                    r0.f47582c = r3
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r4, kotlin.coroutines.Continuation r5) {
                    r3 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4
                    if (r4 == 0) goto L35
                    boolean r0 = r4.isCommandCompleted()
                    r1 = 1
                    if (r0 != r1) goto L35
                    com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r4.getData()
                    com.apple.android.music.profiles.CuratorViewModel r2 = r3.f47580a
                    if (r0 == 0) goto L22
                    int r0 = r0.length
                    if (r0 != 0) goto L18
                    r0 = r1
                    goto L19
                L18:
                    r0 = 0
                L19:
                    r0 = r0 ^ r1
                    if (r0 != r1) goto L22
                    com.apple.android.music.profiles.GenericProfileViewModel$a r3 = r3.f47581b
                    r2.handleProfileRequestResponse(r4, r3)
                    goto L35
                L22:
                    java.lang.String r4 = "<this>"
                    Nj.G r3 = r3.f47582c
                    kotlin.jvm.internal.l.g(r3, r4)
                    java.lang.Object r3 = com.apple.android.music.profiles.CuratorViewModel.access$fetchAppleCuratorGrouping(r2, r5)
                    fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
                    if (r3 != r4) goto L32
                    return r3
                L32:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
                L35:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        public d(com.apple.android.music.profiles.CuratorViewModel r1, com.apple.android.music.profiles.GenericProfileViewModel.a r2, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles.CuratorViewModel.d> r3) {
                r0 = this;
                r0.f47578d = r1
                r0.f47579e = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.profiles.CuratorViewModel$d r0 = new com.apple.android.music.profiles.CuratorViewModel$d
                com.apple.android.music.profiles.CuratorViewModel r1 = r2.f47578d
                com.apple.android.music.profiles.GenericProfileViewModel$a r2 = r2.f47579e
                r0.<init>(r1, r2, r4)
                r0.f47577c = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.profiles.CuratorViewModel$d r0 = (com.apple.android.music.profiles.CuratorViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f47576b
                com.apple.android.music.profiles.CuratorViewModel r2 = r11.f47578d
                r3 = 2
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L26
                if (r1 == r5) goto L1c
                if (r1 != r3) goto L14
                p020ai.r.b(r12)
                goto Lf0
            L14:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1c:
                com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r11.f47575a
                java.lang.Object r6 = r11.f47577c
                Nj.G r6 = (Nj.G) r6
                p020ai.r.b(r12)
                goto L48
            L26:
                p020ai.r.b(r12)
                java.lang.Object r12 = r11.f47577c
                r6 = r12
                Nj.G r6 = (Nj.G) r6
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r12 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r12.getInstance()
                java.lang.String r12 = r2.getId()
                if (r12 != 0) goto L85
                r11.f47577c = r6
                r11.f47575a = r1
                r11.f47576b = r5
                java.lang.Object r12 = com.apple.android.music.profiles.CuratorViewModel.access$getCuratorIDFromLibrary(r2, r11)
                if (r12 != r0) goto L48
                goto Lef
            L48:
                java.lang.String r12 = (java.lang.String) r12
                if (r12 == 0) goto L50
                r2.setId(r12)
                goto L85
            L50:
                java.lang.Exception r11 = new java.lang.Exception
                java.lang.Long r12 = r2.getPersistentId()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Unable to get Curator Id from persistentID "
                r0.<init>(r1)
                r0.append(r12)
                java.lang.String r12 = " "
                r0.append(r12)
                java.lang.String r12 = r0.toString()
                r11.<init>(r12)
                com.apple.android.music.profiles.W$a r12 = new com.apple.android.music.profiles.W$a
                r12.<init>(r4)
                r2.setUiState(r12)
                com.apple.android.music.common.T0 r12 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                r12.<init>(r0, r4, r11)
                androidx.lifecycle.MediatorLiveData r11 = r2.getMGenericProfileResult()
                r11.postValue(r12)
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
            L85:
                com.apple.android.music.mediaapi.models.Curator r12 = new com.apple.android.music.mediaapi.models.Curator
                r12.<init>()
                java.lang.String r7 = r2.getId()
                r12.setId(r7)
                com.apple.android.music.mediaapi.models.Type r7 = com.apple.android.music.mediaapi.models.Type.CURATORS
                java.lang.String r7 = r7.getType()
                r12.setType(r7)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r7 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
                r7.<init>()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r12 = r7.forEntity(r12)
                java.util.Map r7 = com.apple.android.music.profiles.CuratorViewModel.access$getParams$p(r2)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r12 = r12.withUrlQueryParams(r7)
                java.lang.Integer r7 = new java.lang.Integer
                r7.<init>(r5)
                java.util.Set r7 = G.b.m(r7)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r7 = r12.withSources(r7)
                java.lang.Integer r8 = new java.lang.Integer
                r8.<init>(r5)
                java.lang.Integer r5 = new java.lang.Integer
                r5.<init>(r3)
                java.lang.Integer r9 = new java.lang.Integer
                r10 = 8
                r9.<init>(r10)
                java.lang.Integer[] r5 = new java.lang.Integer[]{r8, r5, r9}
                java.util.Set r5 = p042bi.n.q0(r5)
                r7.withMergeStrategy(r5)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r12 = r12.build()
                Qj.g r12 = r1.queryEntityWithFlow(r12)
                com.apple.android.music.profiles.CuratorViewModel$d$a r1 = new com.apple.android.music.profiles.CuratorViewModel$d$a
                com.apple.android.music.profiles.GenericProfileViewModel$a r5 = r11.f47579e
                r1.<init>(r2, r5, r6)
                r11.f47577c = r4
                r11.f47575a = r4
                r11.f47576b = r3
                java.lang.Object r11 = r12.collect(r1, r11)
                if (r11 != r0) goto Lf0
            Lef:
                return r0
            Lf0:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.CuratorViewModel", f = "CuratorViewModel.kt", l = {241}, m = "queryLibraryEntityMetadata")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f47583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f47584b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.CuratorViewModel f47585c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f47586d;

        public e(com.apple.android.music.profiles.CuratorViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles.CuratorViewModel.e> r2) {
                r0 = this;
                r0.f47585c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.f47584b = r3
                int r3 = r2.f47586d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.f47586d = r3
                r3 = 0
                r0 = 0
                com.apple.android.music.profiles.CuratorViewModel r1 = r2.f47585c
                java.lang.Object r2 = com.apple.android.music.profiles.CuratorViewModel.access$queryLibraryEntityMetadata(r1, r3, r0, r2)
                return r2
        }
    }

    public CuratorViewModel(com.apple.android.music.viewmodel.a r2, com.apple.android.music.viewmodel.a r3, com.apple.android.music.library2.LibraryViewModel r4, com.apple.android.music.viewmodel.c r5) {
            r1 = this;
            java.lang.String r0 = "activityLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "playerLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "notifyActivityOfChanges"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>(r2, r3, r4, r5)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "extend"
            java.lang.String r4 = "editorialArtwork"
            r2.<init>(r3, r4)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "include"
            java.lang.String r5 = "playlists"
            r3.<init>(r4, r5)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "relate[playlists]"
            java.lang.String r0 = "curator"
            r4.<init>(r5, r0)
            kotlin.Pair[] r2 = new kotlin.Pair[]{r2, r3, r4}
            java.util.LinkedHashMap r2 = p042bi.H.t(r2)
            r1.params = r2
            return
    }

    public static final /* synthetic */ java.lang.Object access$fetchAppleCuratorGrouping(com.apple.android.music.profiles.CuratorViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.fetchAppleCuratorGrouping(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getCuratorIDFromLibrary(com.apple.android.music.profiles.CuratorViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.getCuratorIDFromLibrary(r1)
            return r0
    }

    public static final /* synthetic */ java.util.Map access$getParams$p(com.apple.android.music.profiles.CuratorViewModel r0) {
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.params
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$queryLibraryEntityMetadata(com.apple.android.music.profiles.CuratorViewModel r0, M6.d r1, boolean r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.queryLibraryEntityMetadata(r1, r2, r3)
            return r0
    }

    private final java.lang.Object fetchAppleCuratorGrouping(kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            boolean r2 = r1 instanceof com.apple.android.music.profiles.CuratorViewModel.a
            if (r2 == 0) goto L17
            r2 = r1
            com.apple.android.music.profiles.CuratorViewModel$a r2 = (com.apple.android.music.profiles.CuratorViewModel.a) r2
            int r3 = r2.f47570e
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f47570e = r3
            goto L1c
        L17:
            com.apple.android.music.profiles.CuratorViewModel$a r2 = new com.apple.android.music.profiles.CuratorViewModel$a
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.f47568c
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f47570e
            java.lang.String r5 = "grouping"
            r6 = 1
            r7 = 0
            if (r4 == 0) goto L3b
            if (r4 != r6) goto L33
            java.lang.String r0 = r2.f47567b
            com.apple.android.music.profiles.CuratorViewModel r2 = r2.f47566a
            p020ai.r.b(r1)
            r10 = r2
            goto L91
        L33:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3b:
            p020ai.r.b(r1)
            java.lang.String r1 = r0.getId()
            if (r1 != 0) goto L5d
            com.apple.android.music.profiles.W$a r1 = new com.apple.android.music.profiles.W$a
            r1.<init>(r7)
            r0.setUiState(r1)
            com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.FAIL
            r1.<init>(r2, r7, r7)
            androidx.lifecycle.MediatorLiveData r0 = r0.getMGenericProfileResult()
            r0.postValue(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L5d:
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r4 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r4.<init>()
            com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r8 = com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.APPLE_CURATOR_ID
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r4 = r4.withGroup(r8, r1)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r9 = "include"
            r8.<init>(r9, r5)
            java.util.Map r8 = p042bi.G.o(r8)
            java.util.HashMap r8 = X8.r.a(r8)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r9 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r9 = r9.getInstance()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r4 = r4.build()
            r2.f47566a = r0
            r2.f47567b = r1
            r2.f47570e = r6
            java.lang.Object r2 = r9.getGroupResponse(r4, r8, r2)
            if (r2 != r3) goto L8e
            return r3
        L8e:
            r10 = r0
            r0 = r1
            r1 = r2
        L91:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
            if (r1 == 0) goto La2
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getData()
            if (r1 == 0) goto La2
            java.lang.Object r1 = p042bi.n.S(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            goto La3
        La2:
            r1 = r7
        La3:
            if (r1 == 0) goto Lc0
            java.util.Map r2 = r1.getRelationships()
            if (r2 == 0) goto Lc0
            java.lang.Object r2 = r2.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto Lc0
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            if (r2 == 0) goto Lc0
            java.lang.Object r2 = p042bi.n.S(r2)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            goto Lc1
        Lc0:
            r2 = r7
        Lc1:
            if (r1 == 0) goto L11c
            if (r2 == 0) goto L11c
            r10.setData(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r10.getData()
            if (r0 == 0) goto Ld3
            java.lang.String r0 = r0.getUrl()
            goto Ld4
        Ld3:
            r0 = r7
        Ld4:
            r10.setUrl(r0)
            com.apple.android.music.profiles.a r0 = com.apple.android.music.profiles.C4009a.f47695a
            java.util.ArrayList r0 = r0.f(r2)
            com.apple.android.music.profiles.CuratorViewModel$b r8 = new com.apple.android.music.profiles.CuratorViewModel$b
            java.lang.String r13 = "isHeroImageDark(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)Z"
            r14 = 0
            r9 = 1
            java.lang.Class<com.apple.android.music.profiles.CuratorViewModel> r11 = com.apple.android.music.profiles.CuratorViewModel.class
            java.lang.String r12 = "isHeroImageDark"
            r8.<init>(r9, r10, r11, r12, r13, r14)
            com.apple.android.music.profiles.d0 r14 = com.apple.android.music.profiles.C4009a.b(r1, r8)
            java.util.ArrayList r15 = com.apple.android.music.profiles.C4009a.a(r0)
            com.apple.android.music.profiles.W$d r11 = new com.apple.android.music.profiles.W$d
            java.lang.String r12 = r1.getId()
            java.lang.String r0 = r1.getShortName()
            if (r0 != 0) goto L102
            java.lang.String r0 = r1.getTitle()
        L102:
            r13 = r0
            r16 = r1
            r11.<init>(r12, r13, r14, r15, r16)
            r1 = r16
            r10.setUiState(r11)
            com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.SUCCESS
            r0.<init>(r2, r1, r7)
            androidx.lifecycle.MediatorLiveData r1 = r10.getMGenericProfileResult()
            r1.postValue(r0)
            goto L12d
        L11c:
            bb.b r1 = new bb.b
            r2 = 2
            r1.<init>(r0, r2)
            C3.C0984b.i(r10, r1)
            com.apple.android.music.profiles.W$a r0 = new com.apple.android.music.profiles.W$a
            r0.<init>(r7)
            r10.setUiState(r0)
        L12d:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final java.lang.String fetchAppleCuratorGrouping$lambda$2(java.util.List r2) {
            int r2 = r2.size()
            java.lang.String r0 = "CuratorViewModel fallback: Successfully loaded "
            java.lang.String r1 = " shelves via apple-curator grouping"
            java.lang.String r2 = J3.C1358q.d(r2, r0, r1)
            return r2
    }

    private static final java.lang.String fetchAppleCuratorGrouping$lambda$3(java.lang.String r1) {
            java.lang.String r0 = "CuratorViewModel fallback: Failed to get curator or grouping data for id="
            java.lang.String r1 = A.b.e(r0, r1)
            return r1
    }

    public static /* synthetic */ java.lang.String g(java.lang.String r0) {
            java.lang.String r0 = fetchAppleCuratorGrouping$lambda$3(r0)
            return r0
    }

    private final java.lang.Object getCuratorIDFromLibrary(kotlin.coroutines.Continuation<? super java.lang.String> r11) {
            r10 = this;
            boolean r0 = r11 instanceof com.apple.android.music.profiles.CuratorViewModel.c
            if (r0 == 0) goto L13
            r0 = r11
            com.apple.android.music.profiles.CuratorViewModel$c r0 = (com.apple.android.music.profiles.CuratorViewModel.c) r0
            int r1 = r0.f47574d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f47574d = r1
            goto L18
        L13:
            com.apple.android.music.profiles.CuratorViewModel$c r0 = new com.apple.android.music.profiles.CuratorViewModel$c
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.f47572b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f47574d
            r3 = 0
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L33
            if (r2 != r4) goto L2b
            com.apple.android.music.profiles.CuratorViewModel r10 = r0.f47571a
            p020ai.r.b(r11)
            goto L89
        L2b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L33:
            p020ai.r.b(r11)
            java.lang.Long r11 = r10.getPersistentId()
            if (r11 == 0) goto Lbd
            long r6 = r11.longValue()
            r8 = 0
            int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r2 <= 0) goto L47
            goto L48
        L47:
            r11 = r5
        L48:
            if (r11 == 0) goto Lbd
            long r6 = r11.longValue()
            com.apple.android.music.mediaapi.models.Curator r11 = new com.apple.android.music.mediaapi.models.Curator
            r11.<init>()
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.CURATORS
            java.lang.String r2 = r2.getType()
            r11.setType(r2)
            r11.setPersistentId(r6)
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 == 0) goto L6c
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            boolean r2 = r2.r()
            goto L6d
        L6c:
            r2 = r3
        L6d:
            if (r2 == 0) goto Lbd
            java.util.ArrayList r11 = C9.G.u(r11)
            if (r11 == 0) goto Lbd
            java.lang.Object r11 = p042bi.v.d0(r11)
            M6.d r11 = (M6.d) r11
            if (r11 != 0) goto L7e
            goto Lbd
        L7e:
            r0.f47571a = r10
            r0.f47574d = r4
            java.lang.Object r11 = r10.queryLibraryEntityMetadata(r11, r3, r0)
            if (r11 != r1) goto L89
            return r1
        L89:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r11 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r11
            if (r11 == 0) goto L92
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r11.getData()
            goto L93
        L92:
            r0 = r5
        L93:
            if (r0 == 0) goto L9d
            int r0 = r0.length
            if (r0 != 0) goto L9a
            r0 = r4
            goto L9b
        L9a:
            r0 = r3
        L9b:
            if (r0 == 0) goto L9e
        L9d:
            r3 = r4
        L9e:
            java.lang.String r0 = "<this>"
            if (r3 != 0) goto Lba
            if (r11 == 0) goto Lb6
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = r11.getData()
            if (r11 == 0) goto Lb6
            java.lang.Object r11 = p042bi.n.S(r11)
            com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
            if (r11 == 0) goto Lb6
            java.lang.String r5 = r11.catalogId()
        Lb6:
            kotlin.jvm.internal.l.g(r10, r0)
            return r5
        Lba:
            kotlin.jvm.internal.l.g(r10, r0)
        Lbd:
            return r5
    }

    private static final java.lang.String getCuratorIDFromLibrary$lambda$5(com.apple.android.music.profiles.CuratorViewModel r2) {
            java.lang.Long r2 = r2.getPersistentId()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getCuratorID() from persistentId "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    private static final java.lang.String getCuratorIDFromLibrary$lambda$8(java.lang.String r1) {
            java.lang.String r0 = "curatorId got from ML "
            java.lang.String r1 = A.b.e(r0, r1)
            return r1
    }

    private static final java.lang.String getCuratorIDFromLibrary$lambda$9() {
            java.lang.String r0 = "getCuratorId() ERROR MediaLibrary could not find the correct id"
            return r0
    }

    private final java.lang.Object queryLibraryEntityMetadata(M6.d r5, boolean r6, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r7) {
            r4 = this;
            boolean r0 = r7 instanceof com.apple.android.music.profiles.CuratorViewModel.e
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.profiles.CuratorViewModel$e r0 = (com.apple.android.music.profiles.CuratorViewModel.e) r0
            int r1 = r0.f47586d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f47586d = r1
            goto L18
        L13:
            com.apple.android.music.profiles.CuratorViewModel$e r0 = new com.apple.android.music.profiles.CuratorViewModel$e
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r4 = r0.f47584b
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f47586d
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L32
            if (r1 != r3) goto L2a
            boolean r6 = r0.f47583a
            p020ai.r.b(r4)
            goto L4d
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            p020ai.r.b(r4)
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 != 0) goto L3c
            return r2
        L3c:
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            zh.m r4 = r4.C(r5, r2)
            r0.f47583a = r6
            r0.f47586d = r3
            java.lang.Object r4 = p515z9.j.b(r4, r0)
            if (r4 != r7) goto L4d
            return r7
        L4d:
            java.lang.String r5 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            com.apple.android.medialibrary.results.l r4 = (com.apple.android.medialibrary.results.l) r4
            r5 = 4
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = C9.G.p(r4, r6, r2, r5)
            return r4
    }

    private static final java.lang.String queryLibraryEntityMetadata$lambda$10(M6.d r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "queryLibraryEntityMetadata() itemInfo: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public com.apple.android.music.profiles.d0 createProfileHeaderData(com.apple.android.music.mediaapi.models.MediaEntity r15) {
            r14 = this;
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r15, r0)
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUBSCRIPTION_COVER
            r1 = 0
            r2 = 2
            r3 = 0
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = com.apple.android.music.mediaapi.models.MediaEntity.getEditorialArtwork$default(r15, r0, r1, r2, r3)
            if (r0 == 0) goto L16
            java.lang.String r4 = r0.getUrl()
            r9 = r4
            goto L17
        L16:
            r9 = r3
        L17:
            r4 = 1
            if (r9 == 0) goto L23
            int r5 = r9.length()
            if (r5 != 0) goto L21
            goto L23
        L21:
            r5 = r1
            goto L24
        L23:
            r5 = r4
        L24:
            r11 = r5 ^ 1
            com.apple.android.music.profiles.d0 r5 = new com.apple.android.music.profiles.d0
            java.lang.String r6 = r15.getId()
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r15.getAttributes()
            if (r4 == 0) goto L38
            java.lang.String r4 = r4.getName()
            r7 = r4
            goto L39
        L38:
            r7 = r3
        L39:
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r15.getAttributes()
            if (r4 == 0) goto L4b
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r4 = r4.getEditorialNotes()
            if (r4 == 0) goto L4b
            java.lang.String r4 = r4.getStandard()
            r8 = r4
            goto L4c
        L4b:
            r8 = r3
        L4c:
            if (r0 == 0) goto L54
            java.lang.String r4 = r0.getBgColor()
            r10 = r4
            goto L55
        L54:
            r10 = r3
        L55:
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r4 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.BRAND_LOGO
            java.lang.String r12 = com.apple.android.music.mediaapi.models.MediaEntity.getEditorialArtworkImageUrl$default(r15, r4, r1, r2, r3)
            boolean r13 = r14.isHeroImageDark(r0)
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
            return r5
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public java.util.List<com.apple.android.music.profiles.o0> extractShelves(com.apple.android.music.mediaapi.models.MediaEntity r14) {
            r13 = this;
            java.lang.String r13 = "entity"
            kotlin.jvm.internal.l.g(r14, r13)
            com.apple.android.music.mediaapi.models.internals.Meta r13 = r14.getMeta()
            if (r13 == 0) goto L1c
            com.apple.android.music.mediaapi.models.internals.Views r13 = r13.getViews()
            if (r13 == 0) goto L1c
            java.lang.String[] r13 = r13.getOrder()
            if (r13 == 0) goto L1c
            java.util.List r13 = p042bi.n.m0(r13)
            goto L31
        L1c:
            java.util.Map r13 = r14.getRelationships()
            if (r13 == 0) goto L2f
            java.util.Set r13 = r13.keySet()
            if (r13 == 0) goto L2f
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.List r13 = p042bi.v.M0(r13)
            goto L31
        L2f:
            bi.x r13 = p042bi.x.f36258a
        L31:
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r13 = r13.iterator()
        L3c:
            boolean r1 = r13.hasNext()
            if (r1 == 0) goto Lb5
            java.lang.Object r1 = r13.next()
            r3 = r1
            java.lang.String r3 = (java.lang.String) r3
            java.util.Map r1 = r14.getRelationships()
            r2 = 0
            if (r1 == 0) goto L57
            java.lang.Object r1 = r1.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            goto L58
        L57:
            r1 = r2
        L58:
            if (r1 == 0) goto L66
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r1.getEntities()
            if (r4 == 0) goto L66
            java.util.List r4 = p042bi.n.m0(r4)
            r5 = r4
            goto L67
        L66:
            r5 = r2
        L67:
            r4 = r5
            java.util.Collection r4 = (java.util.Collection) r4
            if (r4 == 0) goto Laf
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L73
            goto Laf
        L73:
            java.lang.String r4 = r1.getTitle()
            java.lang.String r6 = "latest-releases"
            boolean r7 = kotlin.jvm.internal.l.c(r3, r6)
            if (r7 == 0) goto L82
            W8.c r7 = W8.c.f24804a
            goto L84
        L82:
            W8.c r7 = W8.c.f24807b
        L84:
            boolean r6 = kotlin.jvm.internal.l.c(r3, r6)
            if (r6 == 0) goto L8c
            r6 = 3
            goto L8d
        L8c:
            r6 = 2
        L8d:
            com.apple.android.music.mediaapi.models.internals.Attributes r8 = r1.getAttributes()
            if (r8 == 0) goto L97
            java.lang.String r2 = r8.getDisplayStyle()
        L97:
            java.lang.String r8 = "expanded"
            boolean r10 = kotlin.jvm.internal.l.c(r2, r8)
            java.lang.String r8 = r1.getNext()
            java.lang.Integer r9 = com.apple.android.music.utils.C4170q0.a(r1)
            com.apple.android.music.profiles.o0 r2 = new com.apple.android.music.profiles.o0
            r11 = 13984(0x36a0, float:1.9596E-41)
            r12 = r7
            r7 = r6
            r6 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
        Laf:
            if (r2 == 0) goto L3c
            r0.add(r2)
            goto L3c
        Lb5:
            return r0
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public void getPageResponse(com.apple.android.music.profiles.GenericProfileViewModel.a r5) {
            r4 = this;
            java.lang.String r0 = "requestProfileType"
            kotlin.jvm.internal.l.g(r5, r0)
            Nj.r0 r0 = r4.curatorPageRequestJob
            r1 = 0
            if (r0 == 0) goto L13
            boolean r2 = r0.isActive()
            if (r2 == 0) goto L13
            r0.a(r1)
        L13:
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            Nj.D r3 = r4.getGenericProfileErrorHandler()
            ei.e r2 = r2.plus(r3)
            com.apple.android.music.profiles.CuratorViewModel$d r3 = new com.apple.android.music.profiles.CuratorViewModel$d
            r3.<init>(r4, r5, r1)
            r5 = 2
            Nj.J0 r5 = Nj.C1699g.c(r0, r2, r1, r3, r5)
            r4.curatorPageRequestJob = r5
            return
    }
}

package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface J {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final com.apple.android.music.library2.J.a f44065t = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ com.apple.android.music.library2.J.a f44066a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final java.lang.String f44067b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final java.lang.String f44068c = null;

        static {
                com.apple.android.music.library2.J$a r0 = new com.apple.android.music.library2.J$a
                r0.<init>()
                com.apple.android.music.library2.J.a.f44066a = r0
                java.lang.Class<com.apple.android.music.library2.J> r0 = com.apple.android.music.library2.J.class
                java.lang.String r1 = r0.getName()
                java.lang.String r2 = ".BUNDLE_IS_FOLD_CHANGE"
                java.lang.String r1 = r1.concat(r2)
                com.apple.android.music.library2.J.a.f44067b = r1
                java.lang.String r0 = r0.getName()
                java.lang.String r1 = ".BUNDLE_IS_DOWNLOADED_MODE_ON_FOLD_CHANGE"
                java.lang.String r0 = r0.concat(r1)
                com.apple.android.music.library2.J.a.f44068c = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44069a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f44070b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f44071c = null;

        static {
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState[] r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED     // Catch: java.lang.NoSuchFieldError -> L22
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r4 = 3
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ITEMS_INITIALIZED     // Catch: java.lang.NoSuchFieldError -> L2b
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r4 = 4
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.CONTAINERS_INITIALIZED     // Catch: java.lang.NoSuchFieldError -> L34
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r4 = 5
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.TASTES_INITIALIZED     // Catch: java.lang.NoSuchFieldError -> L3d
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r4 = 6
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.LYRICS_INITIALIZED     // Catch: java.lang.NoSuchFieldError -> L46
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r4 = 7
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.VALIDATING     // Catch: java.lang.NoSuchFieldError -> L50
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r4 = 8
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIAL_IMPORT_IN_PROGRESS     // Catch: java.lang.NoSuchFieldError -> L5a
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r4 = 9
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR     // Catch: java.lang.NoSuchFieldError -> L64
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L64
                r4 = 10
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L64
            L64:
                com.apple.android.music.library2.J.b.f44069a = r0
                com.apple.android.medialibrary.results.h$a[] r0 = com.apple.android.medialibrary.results.h.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.medialibrary.results.h$a r3 = com.apple.android.medialibrary.results.h.a.InitialLoadItemsFailed     // Catch: java.lang.NoSuchFieldError -> L75
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L75
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L75
            L75:
                com.apple.android.medialibrary.results.h$a r3 = com.apple.android.medialibrary.results.h.a.ValidationFailed     // Catch: java.lang.NoSuchFieldError -> L7d
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L7d
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L7d
            L7d:
                com.apple.android.music.library2.J.b.f44070b = r0
                com.apple.android.medialibrary.results.SVMediaError$a[] r0 = com.apple.android.medialibrary.results.SVMediaError.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.medialibrary.results.SVMediaError$a r2 = com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceServerError     // Catch: java.lang.NoSuchFieldError -> L8e
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L8e
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L8e
            L8e:
                com.apple.android.music.library2.J.b.f44071c = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$initializePageContent$1", f = "LibraryTopNavigationFragment.kt", l = {737, 756, 756, 756}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object f44072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Object f44073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f44074c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f44075d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f44076e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f44077f;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$initializePageContent$1$librarySections$1", f = "LibraryTopNavigationFragment.kt", l = {752}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.util.List<? extends com.apple.android.music.library.model.LibrarySections>>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f44078a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f44079b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ java.util.List<com.apple.android.music.library.model.LibrarySections> f44080c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ boolean f44081d;

            public a(com.apple.android.music.library2.J r1, java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r2, boolean r3, kotlin.coroutines.Continuation<? super com.apple.android.music.library2.J.c.a> r4) {
                    r0 = this;
                    com.apple.android.music.common.BaseActivityFragment r1 = (com.apple.android.music.common.BaseActivityFragment) r1
                    r0.f44079b = r1
                    r0.f44080c = r2
                    r0.f44081d = r3
                    r1 = 2
                    r0.<init>(r1, r4)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    com.apple.android.music.library2.J$c$a r3 = new com.apple.android.music.library2.J$c$a
                    com.apple.android.music.common.BaseActivityFragment r0 = r2.f44079b
                    java.util.List<com.apple.android.music.library.model.LibrarySections> r1 = r2.f44080c
                    boolean r2 = r2.f44081d
                    r3.<init>(r0, r1, r2, r4)
                    return r3
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.util.List<? extends com.apple.android.music.library.model.LibrarySections>> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.library2.J$c$a r0 = (com.apple.android.music.library2.J.c.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f44078a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    return r4
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    com.apple.android.music.common.BaseActivityFragment r4 = r3.f44079b
                    com.apple.android.music.library2.LibraryViewModel r4 = r4.getLibraryViewModel()
                    r3.f44078a = r2
                    java.util.List<com.apple.android.music.library.model.LibrarySections> r1 = r3.f44080c
                    boolean r2 = r3.f44081d
                    java.lang.Object r3 = r4.getSectionHeaderList$app_fuseRelease(r1, r2, r3)
                    if (r3 != r0) goto L2b
                    return r0
                L2b:
                    return r3
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$initializePageContent$1$pinsQueryResults$1", f = "LibraryTopNavigationFragment.kt", l = {755}, m = "invokeSuspend")
        public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.results.l>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f44082a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f44083b;

            public b(com.apple.android.music.library2.J r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library2.J.c.b> r2) {
                    r0 = this;
                    com.apple.android.music.common.BaseActivityFragment r1 = (com.apple.android.music.common.BaseActivityFragment) r1
                    r0.f44083b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.library2.J$c$b r1 = new com.apple.android.music.library2.J$c$b
                    com.apple.android.music.common.BaseActivityFragment r0 = r0.f44083b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.results.l> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.library2.J$c$b r0 = (com.apple.android.music.library2.J.c.b) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f44082a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    return r4
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    com.apple.android.music.common.BaseActivityFragment r4 = r3.f44083b
                    com.apple.android.music.library2.LibraryViewModel r4 = r4.getLibraryViewModel()
                    r3.f44082a = r2
                    java.lang.Object r3 = r4.getLibraryPins$app_fuseRelease(r3)
                    if (r3 != r0) goto L27
                    return r0
                L27:
                    return r3
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.library2.J$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$initializePageContent$1$recentsQueryResults$1", f = "LibraryTopNavigationFragment.kt", l = {753}, m = "invokeSuspend")
        public static final class C0530c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.results.l>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f44084a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f44085b;

            public C0530c(com.apple.android.music.library2.J r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library2.J.c.C0530c> r2) {
                    r0 = this;
                    com.apple.android.music.common.BaseActivityFragment r1 = (com.apple.android.music.common.BaseActivityFragment) r1
                    r0.f44085b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.library2.J$c$c r1 = new com.apple.android.music.library2.J$c$c
                    com.apple.android.music.common.BaseActivityFragment r0 = r0.f44085b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.results.l> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.library2.J$c$c r0 = (com.apple.android.music.library2.J.c.C0530c) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f44084a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    return r4
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    com.apple.android.music.common.BaseActivityFragment r4 = r3.f44085b
                    com.apple.android.music.library2.LibraryViewModel r4 = r4.getLibraryViewModel()
                    r3.f44084a = r2
                    java.lang.Object r3 = r4.getLibraryRecents$app_fuseRelease(r3)
                    if (r3 != r0) goto L27
                    return r0
                L27:
                    return r3
            }
        }

        public c(com.apple.android.music.library2.J r1, boolean r2, kotlin.coroutines.Continuation<? super com.apple.android.music.library2.J.c> r3) {
                r0 = this;
                com.apple.android.music.common.BaseActivityFragment r1 = (com.apple.android.music.common.BaseActivityFragment) r1
                r0.f44076e = r1
                r0.f44077f = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.library2.J$c r0 = new com.apple.android.music.library2.J$c
                com.apple.android.music.common.BaseActivityFragment r1 = r2.f44076e
                boolean r2 = r2.f44077f
                r0.<init>(r1, r2, r4)
                r0.f44075d = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library2.J$c r0 = (com.apple.android.music.library2.J.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f44074c
                com.apple.android.music.common.BaseActivityFragment r2 = r11.f44076e
                r3 = 3
                r4 = 4
                r5 = 2
                r6 = 1
                boolean r7 = r11.f44077f
                if (r1 == 0) goto L5c
                if (r1 == r6) goto L54
                if (r1 == r5) goto L43
                if (r1 == r3) goto L2f
                if (r1 != r4) goto L27
                java.lang.Object r0 = r11.f44073b
                java.util.List r0 = (java.util.List) r0
                java.lang.Object r1 = r11.f44072a
                com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
                java.lang.Object r11 = r11.f44075d
                com.apple.android.music.library2.LibraryViewModel r11 = (com.apple.android.music.library2.LibraryViewModel) r11
                p020ai.r.b(r12)
                goto L116
            L27:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L2f:
                java.lang.Object r1 = r11.f44073b
                com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
                java.lang.Object r3 = r11.f44072a
                com.apple.android.music.library2.LibraryViewModel r3 = (com.apple.android.music.library2.LibraryViewModel) r3
                java.lang.Object r5 = r11.f44075d
                Nj.N r5 = (Nj.N) r5
                p020ai.r.b(r12)
                r10 = r3
                r3 = r1
                r1 = r10
                goto L101
            L43:
                java.lang.Object r1 = r11.f44073b
                com.apple.android.music.library2.LibraryViewModel r1 = (com.apple.android.music.library2.LibraryViewModel) r1
                java.lang.Object r5 = r11.f44072a
                Nj.N r5 = (Nj.N) r5
                java.lang.Object r6 = r11.f44075d
                Nj.N r6 = (Nj.N) r6
                p020ai.r.b(r12)
                goto Led
            L54:
                java.lang.Object r1 = r11.f44075d
                Nj.G r1 = (Nj.G) r1
                p020ai.r.b(r12)
                goto L74
            L5c:
                p020ai.r.b(r12)
                java.lang.Object r12 = r11.f44075d
                r1 = r12
                Nj.G r1 = (Nj.G) r1
                com.apple.android.music.library2.LibraryViewModel r12 = r2.getLibraryViewModel()
                r11.f44075d = r1
                r11.f44074c = r6
                java.lang.Object r12 = r12.isLibraryEmpty(r11)
                if (r12 != r0) goto L74
                goto L111
            L74:
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                r2.getClass()
                com.apple.android.music.library2.LibraryViewModel r6 = r2.getLibraryViewModel()
                r6.isDownloadedMusicMode()
                com.apple.android.music.library2.LibraryViewModel r6 = r2.getLibraryViewModel()
                r6.hasDownloadedContent()
                if (r7 != 0) goto La6
                com.apple.android.music.library2.LibraryViewModel r6 = r2.getLibraryViewModel()
                boolean r6 = r6.isDownloadedMusicMode()
                if (r6 == 0) goto La6
                com.apple.android.music.library2.LibraryViewModel r6 = r2.getLibraryViewModel()
                boolean r6 = r6.hasDownloadedContent()
                if (r6 != 0) goto La6
                r2.finish()
                goto L11b
            La6:
                com.apple.android.music.library2.LibraryViewModel r6 = r2.getLibraryViewModel()
                java.util.List r6 = r6.getUserSelectedSectionHeaders(r12, r7)
                java.util.Objects.toString(r6)
                if (r12 == 0) goto Lbb
                com.apple.android.music.library2.LibraryViewModel r11 = r2.getLibraryViewModel()
                r11.initializeEmptyLibraryPage(r6, r7)
                goto L11b
            Lbb:
                com.apple.android.music.library2.J$c$a r12 = new com.apple.android.music.library2.J$c$a
                r8 = 0
                r12.<init>(r2, r6, r7, r8)
                Nj.O r6 = Nj.C1699g.a(r1, r8, r8, r12, r3)
                com.apple.android.music.library2.J$c$c r12 = new com.apple.android.music.library2.J$c$c
                r12.<init>(r2, r8)
                Nj.O r12 = Nj.C1699g.a(r1, r8, r8, r12, r3)
                com.apple.android.music.library2.J$c$b r9 = new com.apple.android.music.library2.J$c$b
                r9.<init>(r2, r8)
                Nj.O r1 = Nj.C1699g.a(r1, r8, r8, r9, r3)
                com.apple.android.music.library2.LibraryViewModel r8 = r2.getLibraryViewModel()
                r11.f44075d = r6
                r11.f44072a = r12
                r11.f44073b = r8
                r11.f44074c = r5
                java.lang.Object r1 = r1.O(r11)
                if (r1 != r0) goto Lea
                goto L111
            Lea:
                r5 = r12
                r12 = r1
                r1 = r8
            Led:
                com.apple.android.medialibrary.results.l r12 = (com.apple.android.medialibrary.results.l) r12
                r11.f44075d = r5
                r11.f44072a = r1
                r11.f44073b = r12
                r11.f44074c = r3
                java.lang.Object r3 = r6.l(r11)
                if (r3 != r0) goto Lfe
                goto L111
            Lfe:
                r10 = r3
                r3 = r12
                r12 = r10
            L101:
                java.util.List r12 = (java.util.List) r12
                r11.f44075d = r1
                r11.f44072a = r3
                r11.f44073b = r12
                r11.f44074c = r4
                java.lang.Object r11 = r5.l(r11)
                if (r11 != r0) goto L112
            L111:
                return r0
            L112:
                r0 = r12
                r12 = r11
                r11 = r1
                r1 = r3
            L116:
                com.apple.android.medialibrary.results.l r12 = (com.apple.android.medialibrary.results.l) r12
                r11.loadEntirePageContents(r1, r0, r12, r7)
            L11b:
                r2.g0()
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryTopNavigationFragment$showLibraryLoadingError$1", f = "LibraryTopNavigationFragment.kt", l = {1604}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.J f44087b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.C3318s0 f44088c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p308oi.a<kotlin.Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.C3318s0 f44089a;

            public a(com.apple.android.music.collection.mediaapi.fragment.C3318s0 r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f44089a = r1
                    return
            }

            @Override // p308oi.a
            public final kotlin.Unit invoke() {
                    r0 = this;
                    com.apple.android.music.collection.mediaapi.fragment.s0 r0 = r0.f44089a
                    r0.invoke()
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public d(com.apple.android.music.library2.J r1, com.apple.android.music.collection.mediaapi.fragment.C3318s0 r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f44087b = r1
                r0.f44088c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.library2.J$d r2 = new com.apple.android.music.library2.J$d
                com.apple.android.music.collection.mediaapi.fragment.s0 r0 = r1.f44088c
                com.apple.android.music.library2.J r1 = r1.f44087b
                r2.<init>(r1, r0, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library2.J$d r0 = (com.apple.android.music.library2.J.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f44086a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r10)
                goto L66
            Ld:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L15:
                p020ai.r.b(r10)
                com.apple.android.music.library2.J r10 = r9.f44087b
                androidx.lifecycle.C r10 = r10.getViewLifecycleOwner()
                androidx.lifecycle.u r3 = r10.getLifecycle()
                androidx.lifecycle.u$b r4 = androidx.lifecycle.AbstractC2922u.b.STARTED
                Xj.c r10 = Nj.Y.f13596a
                Oj.e r10 = Uj.q.f22955a
                Oj.e r6 = r10.z0()
                ei.e r10 = r9.getContext()
                boolean r5 = r6.o0(r10)
                com.apple.android.music.collection.mediaapi.fragment.s0 r10 = r9.f44088c
                if (r5 != 0) goto L57
                androidx.lifecycle.u$b r1 = r3.b()
                androidx.lifecycle.u$b r7 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
                if (r1 == r7) goto L50
                androidx.lifecycle.u$b r1 = r3.b()
                int r1 = r1.compareTo(r4)
                if (r1 < 0) goto L57
                r10.invoke()
                kotlin.Unit r9 = kotlin.Unit.f62964a
                goto L66
            L50:
                androidx.lifecycle.y r9 = new androidx.lifecycle.y
                r10 = 0
                r9.<init>(r10)
                throw r9
            L57:
                com.apple.android.music.library2.J$d$a r7 = new com.apple.android.music.library2.J$d$a
                r7.<init>(r10)
                r9.f44086a = r2
                r8 = r9
                java.lang.Object r9 = androidx.lifecycle.k0.a(r3, r4, r5, r6, r7, r8)
                if (r9 != r0) goto L66
                return r0
            L66:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    static {
            com.apple.android.music.library2.J$a r0 = com.apple.android.music.library2.J.a.f44066a
            com.apple.android.music.library2.J.f44065t = r0
            return
    }

    static boolean t0(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r1) {
            int r1 = r1.f37761a
            r0 = 5
            if (r1 == r0) goto L17
            r0 = 10
            if (r1 == r0) goto L17
            r0 = 11
            if (r1 == r0) goto L17
            r0 = 19
            if (r1 == r0) goto L17
            r0 = 20
            if (r1 == r0) goto L17
            r1 = 0
            return r1
        L17:
            r1 = 1
            return r1
    }

    default void B(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.library2.a r2 = r1.C(r2)
            r1.M0(r2)
            return
    }

    default void B0() {
            r6 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            r1 = 1
            if (r0 == 0) goto L24
            java.lang.String r2 = r6.b0()
            r3 = r0
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            boolean r3 = r3.E()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "recoverLibraryFromStateError/ "
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            p080dc.c.d(r2, r3, r1)
            goto L2d
        L24:
            java.lang.String r2 = r6.b0()
            java.lang.String r3 = "recoverLibraryFromStateError/ MediaLibrary instance is still NULL"
            p080dc.c.d(r2, r3, r1)
        L2d:
            boolean r2 = r6.canLoadContent()
            if (r2 != 0) goto L43
            r6.Q0()
            boolean r0 = F9.o.t()
            if (r0 != 0) goto L3f
            r6.K(r1)
        L3f:
            r6.r()
            return
        L43:
            if (r0 != 0) goto L49
            r6.i0()
            return
        L49:
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            long r1 = r0.q0()
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L59
            r6.i0()
            return
        L59:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = r0.f37779h
            com.apple.android.medialibrary.results.h r2 = r0.f37792v
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r1 != r3) goto L83
            if (r2 == 0) goto L83
            boolean r0 = r0.E()
            if (r0 == 0) goto L6d
            r6.q0()
            return
        L6d:
            com.apple.android.medialibrary.results.h$a r0 = com.apple.android.medialibrary.results.h.a.ResourcesFailed
            com.apple.android.medialibrary.results.h$a r1 = r2.f37822a
            if (r1 != r0) goto L77
            r6.q0()
            return
        L77:
            com.apple.android.medialibrary.results.h$a r0 = com.apple.android.medialibrary.results.h.a.InitialLoadItemsFailed
            if (r1 != r0) goto L7f
            r6.G0()
            return
        L7f:
            r6.i0()
            return
        L83:
            r6.i0()
            return
    }

    default com.apple.android.music.library2.C3643a C(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r7) {
            r6 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            r1 = 0
            if (r0 == 0) goto Lc
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            goto Ld
        Lc:
            r0 = r1
        Ld:
            t0(r7)
            java.util.Objects.toString(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
            if (r0 != r2) goto L19
            goto Le3
        L19:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            java.lang.String r4 = "getString(...)"
            if (r0 != r2) goto L48
            boolean r0 = t0(r7)
            if (r0 == 0) goto L48
            android.content.Context r7 = r6.getContext()
            r0 = 2132018679(0x7f1405f7, float:1.9675671E38)
            if (r7 == 0) goto L33
            r7.getString(r0)
        L33:
            com.apple.android.music.library2.a r7 = new com.apple.android.music.library2.a
            android.content.Context r6 = r6.requireContext()
            java.lang.String r6 = r6.getString(r0)
            kotlin.jvm.internal.l.f(r6, r4)
            java.lang.Float r0 = java.lang.Float.valueOf(r3)
            r7.<init>(r6, r0, r1)
            return r7
        L48:
            int r0 = r7.f37761a
            r2 = -1
            if (r0 != r2) goto L61
            com.apple.android.music.library2.a r7 = new com.apple.android.music.library2.a
            android.content.Context r6 = r6.requireContext()
            r0 = 2132018643(0x7f1405d3, float:1.9675598E38)
            java.lang.String r6 = r6.getString(r0)
            kotlin.jvm.internal.l.f(r6, r4)
            r7.<init>(r6, r1, r1)
            return r7
        L61:
            r2 = 4
            if (r0 == r2) goto L118
            r2 = 50
            if (r0 == r2) goto Lf9
            r2 = 11
            r5 = 2132018642(0x7f1405d2, float:1.9675596E38)
            if (r0 == r2) goto Le4
            r2 = 12
            if (r0 == r2) goto Le4
            r2 = 21
            if (r0 == r2) goto Lb3
            r2 = 22
            if (r0 == r2) goto Lb3
            r7 = 30
            if (r0 == r7) goto Le3
            r7 = 31
            if (r0 == r7) goto Le3
            switch(r0) {
                case 60: goto Le4;
                case 61: goto L9b;
                case 62: goto L9b;
                case 63: goto L9b;
                default: goto L86;
            }
        L86:
            com.apple.android.music.library2.a r7 = new com.apple.android.music.library2.a
            android.content.Context r6 = r6.requireContext()
            java.lang.String r6 = r6.getString(r5)
            kotlin.jvm.internal.l.f(r6, r4)
            java.lang.Float r0 = java.lang.Float.valueOf(r3)
            r7.<init>(r6, r0, r1)
            return r7
        L9b:
            com.apple.android.music.library2.a r7 = new com.apple.android.music.library2.a
            android.content.Context r6 = r6.requireContext()
            r0 = 2132018641(0x7f1405d1, float:1.9675594E38)
            java.lang.String r6 = r6.getString(r0)
            kotlin.jvm.internal.l.f(r6, r4)
            java.lang.Float r0 = java.lang.Float.valueOf(r3)
            r7.<init>(r6, r0, r1)
            return r7
        Lb3:
            boolean r0 = r7 instanceof p492y6.c
            if (r0 == 0) goto Lba
            y6.c r7 = (p492y6.c) r7
            goto Lbb
        Lba:
            r7 = r1
        Lbb:
            if (r7 == 0) goto Le3
            long r2 = r7.f84881d
            float r0 = (float) r2
            long r2 = r7.f84882e
            float r7 = (float) r2
            r2 = 0
            int r3 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r3 <= 0) goto Lce
            r2 = 100
            float r2 = (float) r2
            float r0 = r0 * r2
            float r2 = r0 / r7
        Lce:
            com.apple.android.music.library2.a r7 = new com.apple.android.music.library2.a
            android.content.Context r6 = r6.requireContext()
            java.lang.String r6 = r6.getString(r5)
            kotlin.jvm.internal.l.f(r6, r4)
            java.lang.Float r0 = java.lang.Float.valueOf(r2)
            r7.<init>(r6, r0, r1)
            return r7
        Le3:
            return r1
        Le4:
            com.apple.android.music.library2.a r7 = new com.apple.android.music.library2.a
            android.content.Context r6 = r6.requireContext()
            java.lang.String r6 = r6.getString(r5)
            kotlin.jvm.internal.l.f(r6, r4)
            java.lang.Float r0 = java.lang.Float.valueOf(r3)
            r7.<init>(r6, r0, r1)
            return r7
        Lf9:
            com.apple.android.music.library2.a r7 = new com.apple.android.music.library2.a
            android.content.Context r0 = r6.requireContext()
            r2 = 2132018644(0x7f1405d4, float:1.96756E38)
            java.lang.String r0 = r0.getString(r2)
            kotlin.jvm.internal.l.f(r0, r4)
            android.content.Context r6 = r6.requireContext()
            r2 = 2132018650(0x7f1405da, float:1.9675613E38)
            java.lang.String r6 = r6.getString(r2)
            r7.<init>(r0, r1, r6)
            return r7
        L118:
            com.apple.android.music.library2.a r7 = new com.apple.android.music.library2.a
            android.content.Context r6 = r6.requireContext()
            r0 = 2132018680(0x7f1405f8, float:1.9675673E38)
            java.lang.String r6 = r6.getString(r0)
            kotlin.jvm.internal.l.f(r6, r4)
            java.lang.Float r0 = java.lang.Float.valueOf(r3)
            r7.<init>(r6, r0, r1)
            return r7
    }

    void F();

    default void G0() {
            r3 = this;
            r3.x0()
            r3.removeErrorPage()
            r0 = 0
            r3.showLoader(r0)
            Nj.r0 r0 = r3.p0()
            java.lang.String r1 = "recreating MediaLibrary instance in LibraryViewModel.refreshMediaLibraryInstance()"
            if (r0 == 0) goto L15
            J3.I.a(r0, r1)
        L15:
            r0 = 0
            r3.Q(r0)
            Nj.r0 r2 = r3.m()
            if (r2 == 0) goto L22
            J3.I.a(r2, r1)
        L22:
            r3.P0(r0)
            Nj.r0 r2 = r3.H0()
            if (r2 == 0) goto L2e
            J3.I.a(r2, r1)
        L2e:
            r3.W(r0)
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            androidx.lifecycle.x r1 = E.a.g(r1)
            com.apple.android.music.library2.Q r2 = new com.apple.android.music.library2.Q
            r2.<init>(r3, r0)
            r3 = 3
            Nj.C1699g.c(r1, r0, r0, r2, r3)
            return
    }

    default void H(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r2) {
            r1 = this;
            int r0 = r2.f37761a
            com.apple.android.medialibrary.results.SVMediaError r0 = r2.f37762b
            java.util.Objects.toString(r0)
            com.apple.android.music.library2.a r0 = r1.C(r2)
            if (r0 == 0) goto L15
            boolean r2 = r1.d0(r2)
            if (r2 != 0) goto L14
            goto L15
        L14:
            return
        L15:
            r1.M0(r0)
            return
    }

    Nj.InterfaceC1721r0 H0();

    com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent I();

    default boolean I0(com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState r1) {
            r0 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r1, r0)
            int[] r0 = com.apple.android.music.library2.J.b.f44069a
            int r1 = r1.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L12;
                case 2: goto L12;
                case 3: goto L12;
                case 4: goto L12;
                case 5: goto L12;
                case 6: goto L12;
                case 7: goto L12;
                default: goto L10;
            }
        L10:
            r0 = 1
            return r0
        L12:
            r0 = 0
            return r0
    }

    default void K(boolean r2) {
            r1 = this;
            com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            r1.X0(r0, r2)
            return
    }

    default void K0(int r3, java.lang.String r4, boolean r5) {
            r2 = this;
            com.apple.android.music.common.views.Loader r0 = r2.e0()
            if (r0 == 0) goto La
            r1 = 0
            r0.setVisibility(r1)
        La:
            com.apple.android.music.common.views.Loader r0 = r2.e0()
            if (r0 == 0) goto L13
            r0.setIsIndeterminate(r5)
        L13:
            com.apple.android.music.common.views.Loader r5 = r2.e0()
            if (r5 == 0) goto L1c
            r5.setLoaderText(r4)
        L1c:
            com.apple.android.music.common.views.Loader r2 = r2.e0()
            if (r2 == 0) goto L25
            r2.setProgress(r3)
        L25:
            return
    }

    default void M0(com.apple.android.music.library2.C3643a r2) {
            r1 = this;
            if (r2 == 0) goto Lb
            boolean r0 = r1.V()
            if (r0 != 0) goto Lb
            r1.F()
        Lb:
            com.apple.android.music.library2.LibraryViewModel r1 = r1.getLibraryViewModel()
            r1.notifyProgressBannerChanged(r2)
            return
    }

    default Nj.J0 N(androidx.lifecycle.C2925x r5, R4.n r6) {
            r4 = this;
            com.apple.android.music.library2.LibraryViewModel r0 = r4.getLibraryViewModel()
            Qj.g r0 = r0.getMediaLibraryInitializedFlow()
            com.apple.android.music.library2.K r1 = new com.apple.android.music.library2.K
            r2 = 0
            r1.<init>(r4, r6, r2)
            Qj.b0 r3 = new Qj.b0
            r3.<init>(r0, r1)
            com.apple.android.music.library2.L r0 = new com.apple.android.music.library2.L
            r0.<init>(r4, r6, r2)
            Qj.v r4 = new Qj.v
            r4.<init>(r3, r0)
            Nj.J0 r4 = com.apple.android.music.library3.Q0.B(r4, r5)
            return r4
    }

    default boolean N0() {
            r4 = this;
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 == 0) goto Ld
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            long r0 = r4.q0()
            goto Lf
        Ld:
            r0 = -1
        Lf:
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 > 0) goto L17
            r4 = 1
            return r4
        L17:
            r4 = 0
            return r4
    }

    default boolean O0() {
            r2 = this;
            J9.a r0 = r2.getPlaylistSession()
            r1 = 0
            if (r0 == 0) goto Lc
            r2.W0(r1)
            r2 = 1
            return r2
        Lc:
            return r1
    }

    void P0(Nj.InterfaceC1721r0 r1);

    void Q(Nj.InterfaceC1721r0 r1);

    void Q0();

    void R0(Nj.J0 r1);

    void S(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r1);

    default java.lang.String S0(com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState r3) {
            r2 = this;
            int[] r0 = com.apple.android.music.library2.J.b.f44069a
            int r3 = r3.ordinal()
            r3 = r0[r3]
            r0 = 1
            if (r3 == r0) goto L3c
            r1 = 2
            if (r3 == r1) goto L3c
            r1 = 2132018680(0x7f1405f8, float:1.9675673E38)
            switch(r3) {
                case 8: goto L30;
                case 9: goto L3c;
                case 10: goto L20;
                default: goto L14;
            }
        L14:
            android.content.Context r2 = r2.requireContext()
            java.lang.String r2 = r2.getString(r1)
            kotlin.jvm.internal.l.d(r2)
            return r2
        L20:
            r3 = 0
            r2.k(r3, r3, r3, r0)
            android.content.Context r2 = r2.requireContext()
            java.lang.String r2 = r2.getString(r1)
            kotlin.jvm.internal.l.d(r2)
            return r2
        L30:
            android.content.Context r2 = r2.requireContext()
            java.lang.String r2 = r2.getString(r1)
            kotlin.jvm.internal.l.d(r2)
            return r2
        L3c:
            android.content.Context r2 = r2.requireContext()
            r3 = 2132018679(0x7f1405f7, float:1.9675671E38)
            java.lang.String r2 = r2.getString(r3)
            kotlin.jvm.internal.l.d(r2)
            return r2
    }

    default java.lang.String T(boolean r1, boolean r2) {
            r0 = this;
            if (r1 == 0) goto L11
            android.content.Context r0 = r0.requireContext()
            r1 = 2132019188(0x7f1407f4, float:1.9676704E38)
            java.lang.String r0 = r0.getString(r1)
            kotlin.jvm.internal.l.d(r0)
            return r0
        L11:
            if (r2 == 0) goto L22
            android.content.Context r0 = r0.requireContext()
            r1 = 2132018311(0x7f140487, float:1.9674925E38)
            java.lang.String r0 = r0.getString(r1)
            kotlin.jvm.internal.l.d(r0)
            return r0
        L22:
            Qb.a r1 = Qb.a.f15781a
            r1.getClass()
            boolean r1 = Qb.a.h()
            if (r1 == 0) goto L3c
            android.content.Context r0 = r0.requireContext()
            r1 = 2132019502(0x7f14092e, float:1.967734E38)
            java.lang.String r0 = r0.getString(r1)
            kotlin.jvm.internal.l.d(r0)
            return r0
        L3c:
            java.lang.String r0 = ""
            return r0
    }

    default java.lang.String T0() {
            r4 = this;
            android.content.Context r0 = r4.getContext()
            if (r0 != 0) goto Lc
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
        Lc:
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            if (r1 == 0) goto L18
            r2 = r1
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            com.apple.android.medialibrary.results.SVMediaError r2 = r2.f37782k
            goto L19
        L18:
            r2 = 0
        L19:
            r3 = 2132018654(0x7f1405de, float:1.967562E38)
            if (r1 == 0) goto L56
            if (r2 == 0) goto L56
            com.apple.android.medialibrary.results.SVMediaError$a r1 = r2.code()
            java.util.Objects.toString(r1)
            com.apple.android.medialibrary.results.SVMediaError$a r1 = r2.code()
            if (r1 != 0) goto L2f
            r1 = -1
            goto L37
        L2f:
            int[] r2 = com.apple.android.music.library2.J.b.f44071c
            int r1 = r1.ordinal()
            r1 = r2[r1]
        L37:
            r2 = 1
            if (r1 != r2) goto L45
            r4 = 2132018658(0x7f1405e2, float:1.9675629E38)
            java.lang.String r4 = r0.getString(r4)
            kotlin.jvm.internal.l.d(r4)
            return r4
        L45:
            boolean r4 = r4.N0()
            if (r4 == 0) goto L4e
            r3 = 2132018652(0x7f1405dc, float:1.9675617E38)
        L4e:
            java.lang.String r4 = r0.getString(r3)
            kotlin.jvm.internal.l.d(r4)
            return r4
        L56:
            java.lang.String r4 = r0.getString(r3)
            kotlin.jvm.internal.l.d(r4)
            return r4
    }

    default void U() {
            r2 = this;
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r0 = new com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent
            r1 = 50
            r0.<init>(r1)
            r2.B(r0)
            return
    }

    boolean V();

    default com.apple.android.music.library2.S V0() {
            r1 = this;
            com.apple.android.music.library2.S r0 = new com.apple.android.music.library2.S
            r0.<init>(r1)
            return r0
    }

    void W(Nj.InterfaceC1721r0 r1);

    default void W0(boolean r2) {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L19
            J9.a r0 = r1.getPlaylistSession()
            if (r0 == 0) goto L19
            if (r2 == 0) goto L14
            r2 = 61
            r1.notifyActivityOfEvent(r2)
            return
        L14:
            r2 = 62
            r1.notifyActivityOfEvent(r2)
        L19:
            return
    }

    default Nj.J0 X(androidx.lifecycle.C2925x r4, Ck.C1036v r5) {
            r3 = this;
            com.apple.android.music.library2.LibraryViewModel r0 = r3.getLibraryViewModel()
            Qj.g r0 = r0.getMediaLibraryUpdateFlow()
            com.apple.android.music.library2.M r1 = new com.apple.android.music.library2.M
            r2 = 0
            r1.<init>(r3, r5, r2)
            Qj.b0 r5 = new Qj.b0
            r5.<init>(r0, r1)
            com.apple.android.music.library2.N r0 = new com.apple.android.music.library2.N
            r0.<init>(r3, r2)
            Qj.v r3 = new Qj.v
            r3.<init>(r5, r0)
            Nj.J0 r3 = com.apple.android.music.library3.Q0.B(r3, r4)
            return r3
    }

    default void X0(com.apple.android.medialibrary.results.SVMediaError.a r1, boolean r2) {
            r0 = this;
            r0.Z(r1, r2)
            return
    }

    default void Z(com.apple.android.medialibrary.results.SVMediaError.a r11, boolean r12) {
            r10 = this;
            java.util.Objects.toString(r11)
            r0 = 0
            r10.setDisplayOfflineBanner(r0)
            android.content.Context r1 = r10.getContext()
            if (r1 != 0) goto L13
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
        L13:
            com.apple.android.medialibrary.results.SVMediaError$a r2 = com.apple.android.medialibrary.results.SVMediaError.a.DeviceOutOfMemory
            r3 = 0
            r4 = 1
            java.lang.String r5 = " "
            if (r11 == r2) goto Ld9
            com.apple.android.medialibrary.results.SVMediaError$a r2 = com.apple.android.medialibrary.results.SVMediaError.a.ImportFileError
            if (r11 != r2) goto L21
            goto Ld9
        L21:
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            r6 = 2132018683(0x7f1405fb, float:1.967568E38)
            r7 = 2132018682(0x7f1405fa, float:1.9675678E38)
            r8 = 2132018652(0x7f1405dc, float:1.9675617E38)
            if (r2 == 0) goto L38
            com.apple.android.medialibrary.results.SVMediaError$a r2 = com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceSessionNotInitialized
            if (r11 == r2) goto L38
            com.apple.android.medialibrary.results.SVMediaError$a r2 = com.apple.android.medialibrary.results.SVMediaError.a.Unknown
            if (r11 != r2) goto L4c
        L38:
            if (r12 != 0) goto L4c
            boolean r11 = r10.N0()
            if (r11 == 0) goto L41
            r7 = r8
        L41:
            java.lang.String r11 = r1.getString(r7)
            java.lang.String r12 = r1.getString(r6)
        L49:
            r0 = r4
            goto Lf4
        L4c:
            if (r12 == 0) goto L77
            boolean r11 = r10.canLoadContent()
            if (r11 == 0) goto L63
            r11 = 2132018326(0x7f140496, float:1.9674955E38)
            java.lang.String r11 = r1.getString(r11)
            r12 = 2132018325(0x7f140495, float:1.9674953E38)
            java.lang.String r12 = r1.getString(r12)
            goto L71
        L63:
            r11 = 2132018664(0x7f1405e8, float:1.9675641E38)
            java.lang.String r11 = r1.getString(r11)
            r12 = 2132018653(0x7f1405dd, float:1.9675619E38)
            java.lang.String r12 = r1.getString(r12)
        L71:
            r9 = r3
            r3 = r11
            r11 = r12
            r12 = r9
            goto Lf4
        L77:
            com.apple.android.medialibrary.results.SVMediaError$a r12 = com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceSagaAddComputerError
            if (r11 != r12) goto L99
            com.apple.android.medialibrary.library.MediaLibrary r11 = com.apple.android.medialibrary.library.a.d0()
            if (r11 == 0) goto L86
            com.apple.android.medialibrary.library.a r11 = (com.apple.android.medialibrary.library.a) r11
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r11 = r11.f37779h
            goto L87
        L86:
            r11 = r3
        L87:
            java.util.Objects.toString(r11)
            r11 = 2132018243(0x7f140443, float:1.9674787E38)
            java.lang.String r11 = r1.getString(r11)
            r12 = 2132018242(0x7f140442, float:1.9674785E38)
            java.lang.String r12 = r1.getString(r12)
            goto L71
        L99:
            boolean r12 = r10.N0()
            r0 = 2132019961(0x7f140af9, float:1.9678272E38)
            if (r12 == 0) goto Lbb
            java.lang.String r12 = r1.getString(r8)
            int r11 = r11.a()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            java.lang.String r11 = r1.getString(r0, r11)
            java.lang.String r11 = J3.C1334e.a(r12, r5, r11)
            goto Ld3
        Lbb:
            java.lang.String r12 = r1.getString(r7)
            int r11 = r11.a()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            java.lang.String r11 = r1.getString(r0, r11)
            java.lang.String r11 = J3.C1334e.a(r12, r5, r11)
        Ld3:
            java.lang.String r12 = r1.getString(r6)
            goto L49
        Ld9:
            r11 = 2132018685(0x7f1405fd, float:1.9675684E38)
            java.lang.String r11 = r1.getString(r11)
            r12 = 2132018308(0x7f140484, float:1.9674919E38)
            java.lang.String r12 = r1.getString(r12)
            java.lang.String r11 = J3.C1334e.a(r11, r5, r12)
            r12 = 2132018681(0x7f1405f9, float:1.9675676E38)
            java.lang.String r12 = r1.getString(r12)
            goto L49
        Lf4:
            r10.k(r3, r11, r12, r0)
            return
    }

    default void Z0() {
            r3 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto Lb
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            goto Lc
        Lb:
            r0 = 0
        Lc:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r0 != r1) goto L15
            r0 = 0
            r3.K(r0)
            return
        L15:
            Nj.r0 r0 = r3.m()
            if (r0 != 0) goto L31
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            androidx.lifecycle.x r0 = E.a.g(r0)
            R4.n r1 = new R4.n
            r2 = 6
            r1.<init>(r3, r2)
            Nj.J0 r0 = r3.N(r0, r1)
            r3.P0(r0)
            return
        L31:
            Nj.r0 r3 = r3.m()
            if (r3 == 0) goto L3a
            r3.z()
        L3a:
            return
    }

    default void a1(com.apple.android.medialibrary.results.SVMediaError.a r2) {
            r1 = this;
            java.lang.String r0 = "errorCode"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.toString()
            r0 = 0
            r1.X0(r2, r0)
            return
    }

    java.lang.String b0();

    default void b1(p308oi.a<kotlin.Unit> r2) {
            r1 = this;
            Nj.r0 r0 = r1.p0()
            if (r0 != 0) goto L15
            androidx.lifecycle.C r0 = r1.getViewLifecycleOwner()
            androidx.lifecycle.x r0 = E.a.g(r0)
            Nj.J0 r2 = r1.q(r0, r2)
            r1.Q(r2)
        L15:
            return
    }

    default java.lang.String c() {
            r4 = this;
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r0 = r4.I()
            if (r0 == 0) goto L99
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Error: "
            r1.<init>(r2)
            int r0 = r0.f37761a
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            r2 = 1
            java.lang.String r3 = "LF_LoadingErr"
            p080dc.c.d(r3, r1, r2)
            android.content.Context r1 = r4.getContext()
            if (r1 != 0) goto L28
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
        L28:
            r2 = 2
            if (r0 == r2) goto L8e
            r2 = 3
            if (r0 == r2) goto L86
            r2 = 50
            if (r0 == r2) goto L81
            r2 = 51
            if (r0 == r2) goto L79
            switch(r0) {
                case 10: goto L71;
                case 11: goto L69;
                case 12: goto L61;
                default: goto L39;
            }
        L39:
            switch(r0) {
                case 20: goto L59;
                case 21: goto L51;
                case 22: goto L49;
                case 23: goto L41;
                default: goto L3c;
            }
        L3c:
            java.lang.String r0 = r4.T0()
            goto L95
        L41:
            r0 = 2132018660(0x7f1405e4, float:1.9675633E38)
            java.lang.String r0 = r1.getString(r0)
            goto L95
        L49:
            r0 = 2132018661(0x7f1405e5, float:1.9675635E38)
            java.lang.String r0 = r1.getString(r0)
            goto L95
        L51:
            r0 = 2132018659(0x7f1405e3, float:1.967563E38)
            java.lang.String r0 = r1.getString(r0)
            goto L95
        L59:
            r0 = 2132018662(0x7f1405e6, float:1.9675637E38)
            java.lang.String r0 = r1.getString(r0)
            goto L95
        L61:
            r0 = 2132018656(0x7f1405e0, float:1.9675625E38)
            java.lang.String r0 = r1.getString(r0)
            goto L95
        L69:
            r0 = 2132018655(0x7f1405df, float:1.9675623E38)
            java.lang.String r0 = r1.getString(r0)
            goto L95
        L71:
            r0 = 2132018657(0x7f1405e1, float:1.9675627E38)
            java.lang.String r0 = r1.getString(r0)
            goto L95
        L79:
            r0 = 2132018654(0x7f1405de, float:1.967562E38)
            java.lang.String r0 = r1.getString(r0)
            goto L95
        L81:
            java.lang.String r0 = r4.T0()
            goto L95
        L86:
            r0 = 2132018649(0x7f1405d9, float:1.967561E38)
            java.lang.String r0 = r1.getString(r0)
            goto L95
        L8e:
            r0 = 2132018658(0x7f1405e2, float:1.9675629E38)
            java.lang.String r0 = r1.getString(r0)
        L95:
            if (r0 != 0) goto L98
            goto L99
        L98:
            return r0
        L99:
            java.lang.String r4 = r4.T0()
            return r4
    }

    boolean canLoadContent();

    default boolean d0(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r4) {
            r3 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto Lb
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            goto Lc
        Lb:
            r0 = 0
        Lc:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
            r2 = 1
            if (r0 == r1) goto L55
            com.apple.android.music.library2.LibraryViewModel r0 = r3.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r0 = r0.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r0 != r1) goto L1e
            goto L55
        L1e:
            com.apple.android.music.library2.LibraryViewModel r3 = r3.getLibraryViewModel()
            boolean r3 = r3.getIgnoreAllLibraryImportUpdates()
            if (r3 == 0) goto L33
            int r3 = r4.f37761a
            r4 = 50
            if (r3 == r4) goto L53
            r4 = 51
            if (r3 == r4) goto L53
            goto L55
        L33:
            int r3 = r4.f37761a
            if (r3 == 0) goto L55
            if (r3 == r2) goto L55
            r4 = 2
            if (r3 == r4) goto L55
            r4 = 3
            if (r3 == r4) goto L55
            r4 = 10
            if (r3 == r4) goto L55
            r4 = 60
            if (r3 == r4) goto L55
            r4 = 101(0x65, float:1.42E-43)
            if (r3 == r4) goto L55
            r4 = 19
            if (r3 == r4) goto L55
            r4 = 20
            if (r3 == r4) goto L55
        L53:
            r3 = 0
            return r3
        L55:
            return r2
    }

    com.apple.android.music.common.views.Loader e0();

    default void f() {
            r2 = this;
            com.apple.android.music.library2.LibraryViewModel r2 = r2.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.NORMAL
            com.apple.android.music.library.model.LibraryStateInterpretor$State r0 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r0)
            java.lang.String r1 = "generateState(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r2.notifyModeChanged(r0)
            return
    }

    default void f0(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r6) {
            r5 = this;
            int r0 = r6.f37761a
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L54
            r3 = 2
            if (r0 == r3) goto L54
            r3 = 3
            if (r0 == r3) goto L54
            r3 = 12
            if (r0 == r3) goto L45
            r3 = 19
            r4 = 0
            if (r0 == r3) goto L2a
            r3 = 50
            if (r0 == r3) goto L26
            r3 = 51
            if (r0 == r3) goto L26
            switch(r0) {
                case 22: goto L45;
                case 23: goto L45;
                case 24: goto L45;
                default: goto L20;
            }
        L20:
            com.apple.android.medialibrary.results.SVMediaError r5 = r6.f37762b
            java.util.Objects.toString(r5)
            return
        L26:
            r5.k(r4, r4, r4, r1)
            return
        L2a:
            boolean r0 = r6 instanceof p492y6.b
            if (r0 == 0) goto L31
            r4 = r6
            y6.b r4 = (p492y6.b) r4
        L31:
            if (r4 == 0) goto L44
            double r0 = r4.f84880d
            int r6 = (int) r0
            android.content.Context r0 = r5.requireContext()
            r1 = 2132018684(0x7f1405fc, float:1.9675682E38)
            java.lang.String r0 = r0.getString(r1)
            r5.K0(r6, r0, r2)
        L44:
            return
        L45:
            android.content.Context r6 = r5.requireContext()
            r0 = 2132018678(0x7f1405f6, float:1.967567E38)
            java.lang.String r6 = r6.getString(r0)
            r5.K0(r2, r6, r1)
            return
        L54:
            android.content.Context r6 = r5.requireContext()
            r0 = 2132018680(0x7f1405f8, float:1.9675673E38)
            java.lang.String r6 = r6.getString(r0)
            r5.K0(r2, r6, r1)
            return
    }

    void finish();

    default void g0() {
            r1 = this;
            com.apple.android.music.common.views.Loader r1 = r1.e0()
            if (r1 == 0) goto Lb
            r0 = 8
            r1.setVisibility(r0)
        Lb:
            return
    }

    android.app.Activity getActivity();

    android.content.Context getContext();

    com.apple.android.music.library2.LibraryViewModel getLibraryViewModel();

    J9.a getPlaylistSession();

    androidx.lifecycle.C getViewLifecycleOwner();

    androidx.lifecycle.H<androidx.lifecycle.C> getViewLifecycleOwnerLiveData();

    default void i0() {
            r5 = this;
            r5.x0()
            r5.removeErrorPage()
            r0 = 1
            r5.showLoader(r0)
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
            com.apple.android.medialibrary.library.MediaLibrary$g r1 = com.apple.android.medialibrary.library.MediaLibrary.g.UserInitiatedPoll
            D9.k r2 = new D9.k
            r3 = 3
            r2.<init>(r5, r3)
            J4.m1 r4 = new J4.m1
            r4.<init>(r5, r3)
            r0.l(r1, r2, r4)
            return
    }

    default boolean j() {
            r1 = this;
            android.content.Context r1 = r1.getContext()
            boolean r0 = r1 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r0 == 0) goto Lb
            com.apple.android.music.common.activity.BaseActivity r1 = (com.apple.android.music.common.activity.BaseActivity) r1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            if (r1 == 0) goto L13
            boolean r1 = r1.d0()
            return r1
        L13:
            r1 = 0
            return r1
    }

    default void k(java.lang.String r8, java.lang.String r9, java.lang.String r10, boolean r11) {
            r7 = this;
            boolean r0 = A.b.g()
            if (r0 == 0) goto L7e
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.j()
            if (r0 != 0) goto L13
            goto L7e
        L13:
            android.content.Context r0 = r7.getContext()
            if (r0 != 0) goto L1f
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
        L1f:
            if (r8 != 0) goto L25
            java.lang.String r8 = r7.u0()
        L25:
            r3 = r8
            java.lang.String r8 = "getString(...)"
            if (r9 != 0) goto L34
            r9 = 2132018329(0x7f140499, float:1.9674962E38)
            java.lang.String r9 = r0.getString(r9)
            kotlin.jvm.internal.l.f(r9, r8)
        L34:
            r4 = r9
            r9 = 0
            if (r11 == 0) goto L46
            if (r10 != 0) goto L44
            r10 = 2132018681(0x7f1405f9, float:1.9675676E38)
            java.lang.String r10 = r0.getString(r10)
            kotlin.jvm.internal.l.f(r10, r8)
        L44:
            r5 = r10
            goto L47
        L46:
            r5 = r9
        L47:
            r7.g0()
            r8 = 0
            r7.setDisplayOfflineBanner(r8)
            com.apple.android.music.collection.mediaapi.fragment.s0 r1 = new com.apple.android.music.collection.mediaapi.fragment.s0
            r6 = 1
            r2 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            androidx.lifecycle.C r7 = r2.getViewLifecycleOwner()
            androidx.lifecycle.u r7 = r7.getLifecycle()
            androidx.lifecycle.u$b r7 = r7.b()
            androidx.lifecycle.u$b r8 = androidx.lifecycle.AbstractC2922u.b.STARTED
            boolean r7 = r7.a(r8)
            if (r7 == 0) goto L6d
            r1.invoke()
            return
        L6d:
            androidx.lifecycle.C r7 = r2.getViewLifecycleOwner()
            androidx.lifecycle.x r7 = E.a.g(r7)
            com.apple.android.music.library2.J$d r8 = new com.apple.android.music.library2.J$d
            r8.<init>(r2, r1, r9)
            r10 = 3
            Nj.C1699g.c(r7, r9, r9, r8, r10)
        L7e:
            return
    }

    default void l(boolean r5) {
            r4 = this;
            com.apple.android.music.library2.LibraryViewModel r0 = r4.getLibraryViewModel()
            r0.isDownloadedMusicMode()
            com.apple.android.music.library2.LibraryViewModel r0 = r4.getLibraryViewModel()
            r0.isCommitingEditPinChanges()
            com.apple.android.music.library2.LibraryViewModel r0 = r4.getLibraryViewModel()
            boolean r0 = r0.isCommitingEditPinChanges()
            if (r0 == 0) goto L19
            return
        L19:
            Nj.r0 r0 = r4.y()
            r1 = 0
            if (r0 == 0) goto L30
            boolean r0 = r0.isActive()
            r2 = 1
            if (r0 != r2) goto L30
            Nj.r0 r0 = r4.y()
            if (r0 == 0) goto L30
            r0.a(r1)
        L30:
            androidx.lifecycle.C r0 = r4.getViewLifecycleOwner()
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.library2.S r2 = r4.V0()
            com.apple.android.music.library2.J$c r3 = new com.apple.android.music.library2.J$c
            r3.<init>(r4, r5, r1)
            r5 = 2
            Nj.J0 r5 = Nj.C1699g.c(r0, r2, r1, r3, r5)
            r4.R0(r5)
            return
    }

    Nj.InterfaceC1721r0 m();

    void n(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r1);

    default boolean n0(android.view.MenuItem r4, p308oi.l<? super android.view.MenuItem, java.lang.Boolean> r5) {
            r3 = this;
            boolean r0 = r3.j()
            if (r0 == 0) goto L11
            java.lang.Object r3 = r5.invoke(r4)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            return r3
        L11:
            int r0 = r4.getItemId()
            r1 = 16908332(0x102002c, float:2.3877352E-38)
            r2 = 1
            if (r0 == r1) goto L44
            r1 = 2131363698(0x7f0a0772, float:1.8347212E38)
            if (r0 == r1) goto L40
            r1 = 2131363899(0x7f0a083b, float:1.834762E38)
            if (r0 == r1) goto L30
            java.lang.Object r3 = r5.invoke(r4)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            return r3
        L30:
            android.content.Context r4 = r3.getContext()
            if (r4 == 0) goto L4a
            com.apple.android.music.library2.LibraryViewModel r3 = r3.getLibraryViewModel()
            r0 = -1
            r3.createNewPlaylist(r4, r0)
            return r2
        L40:
            r3.W0(r2)
            return r2
        L44:
            boolean r3 = r3.O0()
            if (r3 == 0) goto L4b
        L4a:
            return r2
        L4b:
            java.lang.Object r3 = r5.invoke(r4)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            return r3
    }

    void notifyActivityOfEvent(int r1);

    default boolean o0(p308oi.a<java.lang.Boolean> r4) {
            r3 = this;
            com.apple.android.music.library2.LibraryViewModel r0 = r3.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r0 = r0.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryStateInterpretor$State r0 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r0)
            boolean r1 = r0.isLibrarySectionEditMode()
            r2 = 1
            if (r1 == 0) goto L1f
            com.apple.android.music.library2.LibraryViewModel r4 = r3.getLibraryViewModel()
            r0 = 0
            com.apple.android.music.library2.LibraryViewModel.commitChangesToLibrarySections$default(r4, r0, r2, r0)
            r3.f()
            return r2
        L1f:
            boolean r1 = r0.isLibraryPinsEditMode()
            if (r1 == 0) goto L30
            com.apple.android.music.library2.LibraryViewModel r4 = r3.getLibraryViewModel()
            r4.updatePinItemNewPositions()
            r3.f()
            return r2
        L30:
            boolean r0 = r0.isAddMusicMode()
            if (r0 == 0) goto L3d
            boolean r3 = r3.O0()
            if (r3 == 0) goto L3d
            return r2
        L3d:
            java.lang.Object r3 = r4.invoke()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            return r3
    }

    Nj.InterfaceC1721r0 p0();

    default Nj.J0 q(androidx.lifecycle.C2925x r4, p308oi.a r5) {
            r3 = this;
            com.apple.android.music.library2.LibraryViewModel r0 = r3.getLibraryViewModel()
            Qj.g r0 = r0.getMediaLibraryCreationFlow()
            com.apple.android.music.library2.O r1 = new com.apple.android.music.library2.O
            r2 = 0
            r1.<init>(r5, r3, r2)
            Qj.v r3 = new Qj.v
            r3.<init>(r0, r1)
            Nj.J0 r3 = com.apple.android.music.library3.Q0.B(r3, r4)
            return r3
    }

    default void q0() {
            r3 = this;
            r3.removeErrorPage()
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.library2.P r1 = new com.apple.android.music.library2.P
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    default void r() {
            r2 = this;
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r0 = new com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent
            r1 = -1
            r0.<init>(r1)
            r2.B(r0)
            return
    }

    void removeErrorPage();

    android.content.Context requireContext();

    void setDisplayOfflineBanner(boolean r1);

    void showLoader(boolean r1);

    void showResponseErrorPage(java.lang.String r1, java.lang.String r2, java.lang.String r3, p308oi.a<kotlin.Unit> r4);

    default java.lang.String t(com.apple.android.medialibrary.results.h r3) {
            r2 = this;
            if (r3 == 0) goto L5
            com.apple.android.medialibrary.results.h$a r0 = r3.f37822a
            goto L6
        L5:
            r0 = 0
        L6:
            java.util.Objects.toString(r0)
            if (r3 != 0) goto Lc
            goto L45
        Lc:
            android.content.Context r0 = r2.getContext()
            if (r0 != 0) goto L18
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
        L18:
            boolean r2 = r2.N0()
            if (r2 == 0) goto L2b
            r2 = 2132018663(0x7f1405e7, float:1.967564E38)
            java.lang.String r2 = r0.getString(r2)
            java.lang.String r3 = "getString(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
        L2b:
            com.apple.android.medialibrary.results.h$a r2 = r3.f37822a
            java.util.Objects.toString(r2)
            if (r2 != 0) goto L34
            r2 = -1
            goto L3c
        L34:
            int[] r3 = com.apple.android.music.library2.J.b.f44070b
            int r2 = r2.ordinal()
            r2 = r3[r2]
        L3c:
            r3 = 1
            r1 = 2132018567(0x7f140587, float:1.9675444E38)
            if (r2 == r3) goto L50
            r3 = 2
            if (r2 == r3) goto L48
        L45:
            java.lang.String r2 = ""
            return r2
        L48:
            java.lang.String r2 = r0.getString(r1)
            kotlin.jvm.internal.l.d(r2)
            return r2
        L50:
            java.lang.String r2 = r0.getString(r1)
            kotlin.jvm.internal.l.d(r2)
            return r2
    }

    default void u() {
            r3 = this;
            boolean r0 = r3.canLoadContent()
            if (r0 != 0) goto Ld
            boolean r0 = F9.o.t()
            if (r0 == 0) goto Ld
            goto L28
        Ld:
            Nj.r0 r0 = r3.H0()
            if (r0 != 0) goto L28
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            androidx.lifecycle.x r0 = E.a.g(r0)
            Ck.v r1 = new Ck.v
            r2 = 3
            r1.<init>(r3, r2)
            Nj.J0 r0 = r3.X(r0, r1)
            r3.W(r0)
        L28:
            return
    }

    default java.lang.String u0() {
            r2 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            r2.N0()
            java.util.Objects.toString(r0)
            if (r0 == 0) goto L20
            boolean r1 = r2.N0()
            if (r1 == 0) goto L1b
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.results.h r0 = r0.f37792v
            java.lang.String r2 = r2.t(r0)
            return r2
        L1b:
            java.lang.String r2 = r2.c()
            return r2
        L20:
            android.content.Context r0 = r2.getContext()
            if (r0 != 0) goto L2c
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
        L2c:
            boolean r2 = r2.N0()
            if (r2 == 0) goto L36
            r2 = 2132018663(0x7f1405e7, float:1.967564E38)
            goto L39
        L36:
            r2 = 2132018649(0x7f1405d9, float:1.967561E38)
        L39:
            java.lang.String r2 = r0.getString(r2)
            kotlin.jvm.internal.l.d(r2)
            return r2
    }

    default void x0() {
            r2 = this;
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r0 = new com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent
            r1 = 31
            r0.<init>(r1)
            r2.B(r0)
            return
    }

    Nj.InterfaceC1721r0 y();
}

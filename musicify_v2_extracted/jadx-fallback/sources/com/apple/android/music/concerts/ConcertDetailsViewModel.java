package com.apple.android.music.concerts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 #2\u00020\u0001:\u0002$%B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0006¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 ¨\u0006&"}, d2 = {"Lcom/apple/android/music/concerts/ConcertDetailsViewModel;", "Landroidx/lifecycle/b0;", "", "concertId", "artistId", "Lj8/u;", "dataSource", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lj8/u;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getConcertData", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Ljava/lang/String;", "LPj/h;", "", "loadPage", "LPj/h;", "concert", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lz0/t0;", "", "showTicketSheetState", "Lz0/t0;", "getShowTicketSheetState", "()Lz0/t0;", "setShowTicketSheetState", "(Lz0/t0;)V", "LQj/x0;", "Lcom/apple/android/music/concerts/l;", "concertDetailsUiState", "LQj/x0;", "getConcertDetailsUiState", "()LQj/x0;", "getConcertDetailsUiState$annotations", "()V", "Companion", "a", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConcertDetailsViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    public static final com.apple.android.music.concerts.ConcertDetailsViewModel.a Companion = null;
    private static final java.lang.String TAG = "ConcertDetailsViewModel";
    private final java.lang.String artistId;
    private com.apple.android.music.mediaapi.models.MediaEntity concert;
    private final Qj.x0<com.apple.android.music.concerts.l> concertDetailsUiState;
    private final java.lang.String concertId;
    private final Pj.h<kotlin.Unit> loadPage;
    private p506z0.InterfaceC7000t0<java.lang.Boolean> showTicketSheetState;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements androidx.lifecycle.e0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f42734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f42735b;

        public b(java.lang.String r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.f42734a = r1
                r0.f42735b = r2
                return
        }

        @Override // androidx.lifecycle.e0.c
        public final <T extends androidx.lifecycle.b0> T a(java.lang.Class<T> r7) {
                r6 = this;
                com.apple.android.music.concerts.ConcertDetailsViewModel r0 = new com.apple.android.music.concerts.ConcertDetailsViewModel
                java.lang.String r2 = r6.f42735b
                r3 = 0
                java.lang.String r1 = r6.f42734a
                r4 = 4
                r5 = 0
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertDetailsViewModel$concertDetailsUiState$1", f = "ConcertDetailsViewModel.kt", l = {44}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertDetailsViewModel f42737b;

        public c(com.apple.android.music.concerts.ConcertDetailsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.concerts.ConcertDetailsViewModel.c> r2) {
                r0 = this;
                r0.f42737b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.concerts.ConcertDetailsViewModel$c r1 = new com.apple.android.music.concerts.ConcertDetailsViewModel$c
                com.apple.android.music.concerts.ConcertDetailsViewModel r0 = r0.f42737b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super kotlin.Unit> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.concerts.ConcertDetailsViewModel$c r0 = (com.apple.android.music.concerts.ConcertDetailsViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f42736a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L29
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.concerts.ConcertDetailsViewModel r4 = r3.f42737b
                Pj.h r4 = com.apple.android.music.concerts.ConcertDetailsViewModel.access$getLoadPage$p(r4)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r3.f42736a = r2
                java.lang.Object r3 = r4.I(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertDetailsViewModel$concertDetailsUiState$2$1", f = "ConcertDetailsViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<com.apple.android.music.mediaapi.repository.MediaApiResponse, kotlin.coroutines.Continuation<? super com.apple.android.music.concerts.l>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertDetailsViewModel f42739b;

        public d(com.apple.android.music.concerts.ConcertDetailsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.concerts.ConcertDetailsViewModel.d> r2) {
                r0 = this;
                r0.f42739b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.concerts.ConcertDetailsViewModel$d r0 = new com.apple.android.music.concerts.ConcertDetailsViewModel$d
                com.apple.android.music.concerts.ConcertDetailsViewModel r1 = r1.f42739b
                r0.<init>(r1, r3)
                r0.f42738a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(com.apple.android.music.mediaapi.repository.MediaApiResponse r1, kotlin.coroutines.Continuation<? super com.apple.android.music.concerts.l> r2) {
                r0 = this;
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.concerts.ConcertDetailsViewModel$d r0 = (com.apple.android.music.concerts.ConcertDetailsViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
                r19 = this;
                r0 = r19
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r20)
                java.lang.Object r1 = r0.f42738a
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
                if (r1 == 0) goto L1a
                com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r1.getData()
                if (r3 == 0) goto L1a
                java.lang.Object r3 = p042bi.n.S(r3)
                com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
                goto L1b
            L1a:
                r3 = 0
            L1b:
                boolean r4 = r3 instanceof com.apple.android.music.mediaapi.models.Concert
                if (r4 == 0) goto L22
                com.apple.android.music.mediaapi.models.Concert r3 = (com.apple.android.music.mediaapi.models.Concert) r3
                goto L23
            L22:
                r3 = 0
            L23:
                if (r1 == 0) goto L2f
                com.apple.android.music.mediaapi.models.Error[] r4 = r1.getErrors()
                if (r4 == 0) goto L32
                int r4 = r4.length
                if (r4 != 0) goto L2f
                goto L32
            L2f:
                r2 = 0
                goto L139
            L32:
                if (r3 != 0) goto L35
                goto L2f
            L35:
                java.time.LocalDateTime r7 = r3.getStartLocalDateTime()
                java.time.LocalDateTime r8 = r3.getEndLocalDateTime()
                java.time.ZoneId r9 = r3.getZoneId()
                com.apple.android.music.mediaapi.models.MediaEntity r10 = r3.getArtist()
                com.apple.android.music.mediaapi.models.MediaEntity r11 = r3.getVenue()
                com.apple.android.music.concerts.ConcertDetailsViewModel r0 = r0.f42739b
                if (r7 == 0) goto L11d
                if (r8 == 0) goto L11d
                if (r9 == 0) goto L11d
                if (r10 == 0) goto L11d
                if (r11 != 0) goto L57
                goto L11d
            L57:
                java.util.Map r1 = r10.getRelationships()
                if (r1 == 0) goto L75
                java.lang.String r4 = "default-playable-content"
                java.lang.Object r1 = r1.get(r4)
                com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
                if (r1 == 0) goto L75
                com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
                if (r1 == 0) goto L75
                java.lang.Object r1 = p042bi.n.S(r1)
                com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
                r12 = r1
                goto L76
            L75:
                r12 = 0
            L76:
                java.util.Map r1 = r3.getRelationships()
                if (r1 == 0) goto L94
                java.lang.String r4 = "playlists"
                java.lang.Object r1 = r1.get(r4)
                com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
                if (r1 == 0) goto L94
                com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
                if (r1 == 0) goto L94
                java.lang.Object r1 = p042bi.n.S(r1)
                com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
                r13 = r1
                goto L95
            L94:
                r13 = 0
            L95:
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r3.getAttributes()
                if (r1 == 0) goto La7
                com.apple.android.music.mediaapi.models.Ticket[] r1 = r1.getTickets()
                if (r1 == 0) goto La7
                java.util.List r1 = p042bi.n.m0(r1)
                r14 = r1
                goto La8
            La7:
                r14 = 0
            La8:
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r3.getAttributes()
                if (r1 == 0) goto Lbc
                com.apple.android.music.mediaapi.models.DataProvider[] r1 = r1.getEventDataProviders()
                if (r1 == 0) goto Lbc
                java.lang.Object r1 = p042bi.n.S(r1)
                com.apple.android.music.mediaapi.models.DataProvider r1 = (com.apple.android.music.mediaapi.models.DataProvider) r1
                r15 = r1
                goto Lbd
            Lbc:
                r15 = 0
            Lbd:
                java.util.Map r1 = r3.getViews()
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                com.apple.android.music.mediaapi.models.internals.Meta r5 = r3.getMeta()
                if (r5 == 0) goto L106
                com.apple.android.music.mediaapi.models.internals.Views r5 = r5.getViews()
                if (r5 == 0) goto L106
                java.lang.String[] r5 = r5.getOrder()
                if (r5 == 0) goto L106
                int r6 = r5.length
                r16 = 0
                r2 = r16
            Ldd:
                if (r2 >= r6) goto L106
                r16 = r2
                r2 = r5[r16]
                if (r1 == 0) goto Lf0
                java.lang.Object r17 = r1.get(r2)
                com.apple.android.music.mediaapi.models.internals.Relationship r17 = (com.apple.android.music.mediaapi.models.internals.Relationship) r17
                r19 = r1
                r1 = r17
                goto Lf3
            Lf0:
                r19 = r1
                r1 = 0
            Lf3:
                r17 = r5
                if (r1 == 0) goto Lff
                kotlin.Pair r5 = new kotlin.Pair
                r5.<init>(r2, r1)
                r4.add(r5)
            Lff:
                int r2 = r16 + 1
                r1 = r19
                r5 = r17
                goto Ldd
            L106:
                com.apple.android.music.concerts.ConcertDetailsViewModel.access$setConcert$p(r0, r3)
                com.apple.android.music.concerts.l$c r5 = new com.apple.android.music.concerts.l$c
                java.lang.String r6 = r3.getTitle()
                java.lang.String r16 = com.apple.android.music.concerts.ConcertDetailsViewModel.access$getConcertId$p(r0)
                java.lang.String r17 = r3.getUrl()
                r18 = r4
                r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
                return r5
            L11d:
                com.apple.android.music.concerts.ConcertDetailsViewModel.access$getTAG$cp()
                com.apple.android.music.concerts.ConcertDetailsViewModel.access$getConcertId$p(r0)
                java.util.Objects.toString(r7)
                java.util.Objects.toString(r8)
                java.util.Objects.toString(r9)
                java.util.Objects.toString(r10)
                java.util.Objects.toString(r11)
                com.apple.android.music.concerts.l$a r0 = new com.apple.android.music.concerts.l$a
                r2 = 0
                r0.<init>(r2)
                return r0
            L139:
                com.apple.android.music.concerts.l$a r0 = new com.apple.android.music.concerts.l$a
                if (r1 == 0) goto L147
                com.apple.android.music.mediaapi.models.Error[] r1 = r1.getErrors()
                if (r1 == 0) goto L147
                java.util.List r2 = p042bi.n.m0(r1)
            L147:
                r0.<init>(r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertDetailsViewModel$special$$inlined$flatMapLatest$1", f = "ConcertDetailsViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.concerts.l>, kotlin.Unit, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42740a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f42741b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42742c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p200j8.u f42743d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertDetailsViewModel f42744e;

        public e(kotlin.coroutines.Continuation r1, p200j8.u r2, com.apple.android.music.concerts.ConcertDetailsViewModel r3) {
                r0 = this;
                r0.f42743d = r2
                r0.f42744e = r3
                r2 = 3
                r0.<init>(r2, r1)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.concerts.l> r3, kotlin.Unit r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
                r2 = this;
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                com.apple.android.music.concerts.ConcertDetailsViewModel$e r0 = new com.apple.android.music.concerts.ConcertDetailsViewModel$e
                j8.u r1 = r2.f42743d
                com.apple.android.music.concerts.ConcertDetailsViewModel r2 = r2.f42744e
                r0.<init>(r5, r1, r2)
                r0.f42741b = r3
                r0.f42742c = r4
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r2 = r0.invokeSuspend(r2)
                return r2
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f42740a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L49
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                Qj.h r7 = r6.f42741b
                java.lang.Object r1 = r6.f42742c
                kotlin.Unit r1 = (kotlin.Unit) r1
                com.apple.android.music.concerts.ConcertDetailsViewModel r1 = r6.f42744e
                java.lang.String r3 = com.apple.android.music.concerts.ConcertDetailsViewModel.access$getConcertId$p(r1)
                j8.p r4 = new j8.p
                r5 = 0
                r4.<init>(r3, r5)
                Qj.m0 r3 = new Qj.m0
                r3.<init>(r4)
                Xj.c r4 = Nj.Y.f13596a
                Xj.b r4 = Xj.b.f26480b
                Qj.g r3 = com.apple.android.music.library3.Q0.z(r3, r4)
                com.apple.android.music.concerts.ConcertDetailsViewModel$d r4 = new com.apple.android.music.concerts.ConcertDetailsViewModel$d
                r4.<init>(r1, r5)
                Rj.k r1 = com.apple.android.music.library3.Q0.C(r3, r4)
                r6.f42740a = r2
                java.lang.Object r6 = com.apple.android.music.library3.Q0.q(r7, r1, r6)
                if (r6 != r0) goto L49
                return r0
            L49:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    static {
            com.apple.android.music.concerts.ConcertDetailsViewModel$a r0 = new com.apple.android.music.concerts.ConcertDetailsViewModel$a
            r0.<init>()
            com.apple.android.music.concerts.ConcertDetailsViewModel.Companion = r0
            return
    }

    public ConcertDetailsViewModel(java.lang.String r4, java.lang.String r5, p200j8.u r6) {
            r3 = this;
            java.lang.String r0 = "dataSource"
            kotlin.jvm.internal.l.g(r6, r0)
            r3.<init>()
            r3.concertId = r4
            r3.artistId = r5
            r4 = -1
            r0 = 0
            r1 = 6
            Pj.c r4 = Pj.k.a(r4, r1, r0)
            r3.loadPage = r4
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            z0.C0 r1 = C4.f.h(r1)
            r3.showTicketSheetState = r1
            Qj.c r4 = com.apple.android.music.library3.Q0.D(r4)
            com.apple.android.music.concerts.ConcertDetailsViewModel$c r1 = new com.apple.android.music.concerts.ConcertDetailsViewModel$c
            r1.<init>(r3, r0)
            Qj.y r2 = new Qj.y
            r2.<init>(r4, r1)
            com.apple.android.music.concerts.ConcertDetailsViewModel$e r4 = new com.apple.android.music.concerts.ConcertDetailsViewModel$e
            r4.<init>(r0, r6, r3)
            Rj.k r4 = com.apple.android.music.library3.Q0.H(r2, r4)
            u3.a r6 = androidx.lifecycle.c0.a(r3)
            r0 = 2
            Qj.w0 r0 = Qj.u0.a.a(r0)
            com.apple.android.music.concerts.l$b r1 = new com.apple.android.music.concerts.l$b
            r1.<init>(r5)
            Qj.l0 r4 = com.apple.android.music.library3.Q0.E(r4, r6, r0, r1)
            r3.concertDetailsUiState = r4
            return
    }

    public /* synthetic */ ConcertDetailsViewModel(java.lang.String r1, java.lang.String r2, p200j8.u r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto L9
            j8.u r3 = new j8.u
            r3.<init>()
        L9:
            r0.<init>(r1, r2, r3)
            return
    }

    public static final /* synthetic */ java.lang.String access$getConcertId$p(com.apple.android.music.concerts.ConcertDetailsViewModel r0) {
            java.lang.String r0 = r0.concertId
            return r0
    }

    public static final /* synthetic */ Pj.h access$getLoadPage$p(com.apple.android.music.concerts.ConcertDetailsViewModel r0) {
            Pj.h<kotlin.Unit> r0 = r0.loadPage
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.concerts.ConcertDetailsViewModel.TAG
            return r0
    }

    public static final /* synthetic */ void access$setConcert$p(com.apple.android.music.concerts.ConcertDetailsViewModel r0, com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0.concert = r1
            return
    }

    public static /* synthetic */ void getConcertDetailsUiState$annotations() {
            return
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getConcertData() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.concert
            return r0
    }

    public final Qj.x0<com.apple.android.music.concerts.l> getConcertDetailsUiState() {
            r0 = this;
            Qj.x0<com.apple.android.music.concerts.l> r0 = r0.concertDetailsUiState
            return r0
    }

    public final p506z0.InterfaceC7000t0<java.lang.Boolean> getShowTicketSheetState() {
            r0 = this;
            z0.t0<java.lang.Boolean> r0 = r0.showTicketSheetState
            return r0
    }

    public final void setShowTicketSheetState(p506z0.InterfaceC7000t0<java.lang.Boolean> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.showTicketSheetState = r2
            return
    }
}

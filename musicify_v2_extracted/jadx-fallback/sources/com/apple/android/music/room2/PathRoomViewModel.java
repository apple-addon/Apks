package com.apple.android.music.room2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001:\u0001\u001fB/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R#\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/apple/android/music/room2/PathRoomViewModel;", "Landroidx/lifecycle/b0;", "", "path", "", "queryParams", "LAa/q;", "dataSource", "<init>", "(Ljava/lang/String;Ljava/util/Map;LAa/q;)V", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entities", "", "isTrackRoom", "(Ljava/util/List;)Z", "prepareEntities", "(Ljava/util/List;)Ljava/util/List;", "", "reloadPage", "()V", "LPj/h;", "loadPage", "LPj/h;", "LQj/x0;", "Lcom/apple/android/music/room2/b;", "roomUiStateFlow", "LQj/x0;", "getRoomUiStateFlow", "()LQj/x0;", "getRoomUiStateFlow$annotations", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class PathRoomViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    private final Pj.h<kotlin.Unit> loadPage;
    private final Qj.x0<com.apple.android.music.room2.b> roomUiStateFlow;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.lifecycle.e0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f48676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.Map<java.lang.String, java.lang.String> f48677b;

        public a(java.lang.String r2, java.util.Map<java.lang.String, java.lang.String> r3) {
                r1 = this;
                java.lang.String r0 = "queryParams"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.f48676a = r2
                r1.f48677b = r3
                return
        }

        @Override // androidx.lifecycle.e0.c
        public final <T extends androidx.lifecycle.b0> T a(java.lang.Class<T> r7) {
                r6 = this;
                com.apple.android.music.room2.PathRoomViewModel r0 = new com.apple.android.music.room2.PathRoomViewModel
                java.util.Map<java.lang.String, java.lang.String> r2 = r6.f48677b
                r3 = 0
                java.lang.String r1 = r6.f48676a
                r4 = 4
                r5 = 0
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.room2.PathRoomViewModel$reloadPage$1", f = "PathRoomViewModel.kt", l = {132}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room2.PathRoomViewModel f48679b;

        public b(com.apple.android.music.room2.PathRoomViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.room2.PathRoomViewModel.b> r2) {
                r0 = this;
                r0.f48679b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.room2.PathRoomViewModel$b r1 = new com.apple.android.music.room2.PathRoomViewModel$b
                com.apple.android.music.room2.PathRoomViewModel r0 = r0.f48679b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.room2.PathRoomViewModel$b r0 = (com.apple.android.music.room2.PathRoomViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f48678a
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
                com.apple.android.music.room2.PathRoomViewModel r4 = r3.f48679b
                Pj.h r4 = com.apple.android.music.room2.PathRoomViewModel.access$getLoadPage$p(r4)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r3.f48678a = r2
                java.lang.Object r3 = r4.I(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.room2.PathRoomViewModel$roomUiStateFlow$1", f = "PathRoomViewModel.kt", l = {41}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room2.PathRoomViewModel f48681b;

        public c(com.apple.android.music.room2.PathRoomViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.room2.PathRoomViewModel.c> r2) {
                r0 = this;
                r0.f48681b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.room2.PathRoomViewModel$c r1 = new com.apple.android.music.room2.PathRoomViewModel$c
                com.apple.android.music.room2.PathRoomViewModel r0 = r0.f48681b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super kotlin.Unit> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.room2.PathRoomViewModel$c r0 = (com.apple.android.music.room2.PathRoomViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f48680a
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
                com.apple.android.music.room2.PathRoomViewModel r4 = r3.f48681b
                Pj.h r4 = com.apple.android.music.room2.PathRoomViewModel.access$getLoadPage$p(r4)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r3.f48680a = r2
                java.lang.Object r3 = r4.I(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.room2.PathRoomViewModel$roomUiStateFlow$2$1", f = "PathRoomViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<com.apple.android.music.mediaapi.repository.MediaApiResponse, kotlin.coroutines.Continuation<? super com.apple.android.music.room2.b>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48682a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room2.PathRoomViewModel f48683b;

        public d(com.apple.android.music.room2.PathRoomViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.room2.PathRoomViewModel.d> r2) {
                r0 = this;
                r0.f48683b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.room2.PathRoomViewModel$d r0 = new com.apple.android.music.room2.PathRoomViewModel$d
                com.apple.android.music.room2.PathRoomViewModel r1 = r1.f48683b
                r0.<init>(r1, r3)
                r0.f48682a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(com.apple.android.music.mediaapi.repository.MediaApiResponse r1, kotlin.coroutines.Continuation<? super com.apple.android.music.room2.b> r2) {
                r0 = this;
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.room2.PathRoomViewModel$d r0 = (com.apple.android.music.room2.PathRoomViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r12)
                java.lang.Object r12 = r11.f48682a
                com.apple.android.music.mediaapi.repository.MediaApiResponse r12 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r12
                r0 = 0
                if (r12 == 0) goto L128
                com.apple.android.music.mediaapi.models.Error[] r1 = r12.getErrors()
                if (r1 == 0) goto L15
                int r1 = r1.length
                if (r1 != 0) goto L128
            L15:
                com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r12.getData()
                if (r1 == 0) goto L22
                java.lang.Object r1 = p042bi.n.S(r1)
                com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
                goto L23
            L22:
                r1 = r0
            L23:
                boolean r1 = r1 instanceof com.apple.android.music.mediaapi.models.Room
                com.apple.android.music.room2.PathRoomViewModel r11 = r11.f48683b
                r2 = 0
                r3 = 1
                if (r1 == 0) goto La7
                com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r12.getData()
                if (r12 == 0) goto L38
                java.lang.Object r12 = p042bi.n.S(r12)
                com.apple.android.music.mediaapi.models.MediaEntity r12 = (com.apple.android.music.mediaapi.models.MediaEntity) r12
                goto L39
            L38:
                r12 = r0
            L39:
                if (r12 == 0) goto L56
                java.util.Map r1 = r12.getRelationships()
                if (r1 == 0) goto L56
                java.lang.String r4 = "contents"
                java.lang.Object r1 = r1.get(r4)
                com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
                if (r1 == 0) goto L56
                com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
                if (r1 == 0) goto L56
                java.util.List r1 = p042bi.n.m0(r1)
                goto L57
            L56:
                r1 = r0
            L57:
                java.util.List r8 = r11.prepareEntities(r1)
                r11 = r8
                java.util.Collection r11 = (java.util.Collection) r11
                if (r11 == 0) goto La1
                boolean r11 = r11.isEmpty()
                if (r11 == 0) goto L67
                goto La1
            L67:
                if (r12 == 0) goto L77
                com.apple.android.music.mediaapi.models.internals.Attributes r11 = r12.getAttributes()
                if (r11 == 0) goto L77
                java.lang.String[] r11 = r11.getResourceTypes()
                if (r11 == 0) goto L77
                int r11 = r11.length
                goto L78
            L77:
                r11 = r2
            L78:
                com.apple.android.music.room2.b$c r4 = new com.apple.android.music.room2.b$c
                if (r12 == 0) goto L8e
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r12.getAttributes()
                if (r1 == 0) goto L8e
                com.apple.android.music.mediaapi.models.internals.Title r1 = r1.getTitle()
                if (r1 == 0) goto L8e
                java.lang.String r1 = r1.getStringForDisplay()
                r5 = r1
                goto L8f
            L8e:
                r5 = r0
            L8f:
                if (r12 == 0) goto L95
                java.lang.String r0 = r12.getId()
            L95:
                r9 = r0
                if (r11 <= r3) goto L9a
                r10 = r3
                goto L9b
            L9a:
                r10 = r2
            L9b:
                r6 = 0
                r7 = 0
                r4.<init>(r5, r6, r7, r8, r9, r10)
                return r4
            La1:
                com.apple.android.music.room2.b$a r11 = new com.apple.android.music.room2.b$a
                r11.<init>(r0)
                return r11
            La7:
                com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r12.getData()
                if (r1 == 0) goto Lb2
                java.util.List r1 = p042bi.n.m0(r1)
                goto Lb3
            Lb2:
                r1 = r0
            Lb3:
                java.util.List r8 = r11.prepareEntities(r1)
                r11 = r8
                java.util.Collection r11 = (java.util.Collection) r11
                if (r11 == 0) goto L122
                boolean r11 = r11.isEmpty()
                if (r11 == 0) goto Lc3
                goto L122
            Lc3:
                r11 = r8
                java.lang.Iterable r11 = (java.lang.Iterable) r11
                java.util.ArrayList r1 = new java.util.ArrayList
                r4 = 10
                int r4 = p042bi.p.A(r11, r4)
                r1.<init>(r4)
                java.util.Iterator r11 = r11.iterator()
            Ld5:
                boolean r4 = r11.hasNext()
                if (r4 == 0) goto Le9
                java.lang.Object r4 = r11.next()
                com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
                java.lang.String r4 = r4.getType()
                r1.add(r4)
                goto Ld5
            Le9:
                java.util.Set r11 = p042bi.v.R0(r1)
                int r11 = r11.size()
                com.apple.android.music.room2.b$c r4 = new com.apple.android.music.room2.b$c
                com.apple.android.music.mediaapi.models.internals.RoomAttributes r1 = r12.getAttributes()
                if (r1 == 0) goto Lff
                java.lang.String r1 = r1.getShortTitle()
                r5 = r1
                goto L100
            Lff:
                r5 = r0
            L100:
                com.apple.android.music.mediaapi.models.internals.RoomAttributes r1 = r12.getAttributes()
                if (r1 == 0) goto L10c
                java.lang.String r1 = r1.getShortTitle()
                r6 = r1
                goto L10d
            L10c:
                r6 = r0
            L10d:
                com.apple.android.music.mediaapi.models.internals.RoomAttributes r12 = r12.getAttributes()
                if (r12 == 0) goto L117
                java.lang.String r0 = r12.getSubtitle()
            L117:
                r7 = r0
                if (r11 <= r3) goto L11c
                r10 = r3
                goto L11d
            L11c:
                r10 = r2
            L11d:
                r9 = 0
                r4.<init>(r5, r6, r7, r8, r9, r10)
                return r4
            L122:
                com.apple.android.music.room2.b$a r11 = new com.apple.android.music.room2.b$a
                r11.<init>(r0)
                return r11
            L128:
                com.apple.android.music.room2.b$a r11 = new com.apple.android.music.room2.b$a
                if (r12 == 0) goto L136
                com.apple.android.music.mediaapi.models.Error[] r12 = r12.getErrors()
                if (r12 == 0) goto L136
                java.util.List r0 = p042bi.n.m0(r12)
            L136:
                r11.<init>(r0)
                return r11
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.room2.PathRoomViewModel$special$$inlined$flatMapLatest$1", f = "PathRoomViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.room2.b>, kotlin.Unit, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f48685b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48686c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Aa.q f48687d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48688e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.util.Map f48689f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room2.PathRoomViewModel f48690g;

        public e(kotlin.coroutines.Continuation r1, Aa.q r2, java.lang.String r3, java.util.Map r4, com.apple.android.music.room2.PathRoomViewModel r5) {
                r0 = this;
                r0.f48687d = r2
                r0.f48688e = r3
                r0.f48689f = r4
                r0.f48690g = r5
                r2 = 3
                r0.<init>(r2, r1)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.room2.b> r7, kotlin.Unit r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
                r6 = this;
                Qj.h r7 = (Qj.InterfaceC1833h) r7
                r1 = r9
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                com.apple.android.music.room2.PathRoomViewModel$e r0 = new com.apple.android.music.room2.PathRoomViewModel$e
                Aa.q r2 = r6.f48687d
                java.util.Map r4 = r6.f48689f
                com.apple.android.music.room2.PathRoomViewModel r5 = r6.f48690g
                java.lang.String r3 = r6.f48688e
                r0.<init>(r1, r2, r3, r4, r5)
                r0.f48685b = r7
                r0.f48686c = r8
                kotlin.Unit r6 = kotlin.Unit.f62964a
                java.lang.Object r6 = r0.invokeSuspend(r6)
                return r6
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f48684a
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
                Qj.h r7 = r6.f48685b
                java.lang.Object r1 = r6.f48686c
                kotlin.Unit r1 = (kotlin.Unit) r1
                java.util.Map r1 = r6.f48689f
                Aa.p r3 = new Aa.p
                java.lang.String r4 = r6.f48688e
                r5 = 0
                r3.<init>(r4, r1, r5)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                Xj.c r3 = Nj.Y.f13596a
                Xj.b r3 = Xj.b.f26480b
                Qj.g r1 = com.apple.android.music.library3.Q0.z(r1, r3)
                com.apple.android.music.room2.PathRoomViewModel$d r3 = new com.apple.android.music.room2.PathRoomViewModel$d
                com.apple.android.music.room2.PathRoomViewModel r4 = r6.f48690g
                r3.<init>(r4, r5)
                Rj.k r1 = com.apple.android.music.library3.Q0.C(r1, r3)
                r6.f48684a = r2
                java.lang.Object r6 = com.apple.android.music.library3.Q0.q(r7, r1, r6)
                if (r6 != r0) goto L49
                return r0
            L49:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    public PathRoomViewModel(java.lang.String r10, java.util.Map<java.lang.String, java.lang.String> r11, Aa.q r12) {
            r9 = this;
            java.lang.String r0 = "queryParams"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "dataSource"
            kotlin.jvm.internal.l.g(r12, r0)
            r9.<init>()
            r0 = -1
            r1 = 0
            r2 = 6
            Pj.c r0 = Pj.k.a(r0, r2, r1)
            r9.loadPage = r0
            Qj.c r0 = com.apple.android.music.library3.Q0.D(r0)
            com.apple.android.music.room2.PathRoomViewModel$c r2 = new com.apple.android.music.room2.PathRoomViewModel$c
            r2.<init>(r9, r1)
            Qj.y r1 = new Qj.y
            r1.<init>(r0, r2)
            com.apple.android.music.room2.PathRoomViewModel$e r3 = new com.apple.android.music.room2.PathRoomViewModel$e
            r4 = 0
            r8 = r9
            r6 = r10
            r7 = r11
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8)
            Rj.k r9 = com.apple.android.music.library3.Q0.H(r1, r3)
            u3.a r10 = androidx.lifecycle.c0.a(r8)
            r11 = 2
            Qj.w0 r11 = Qj.u0.a.a(r11)
            com.apple.android.music.room2.b$b r12 = com.apple.android.music.room2.b.C0566b.f48693a
            Qj.l0 r9 = com.apple.android.music.library3.Q0.E(r9, r10, r11, r12)
            r8.roomUiStateFlow = r9
            return
    }

    public PathRoomViewModel(java.lang.String r1, java.util.Map r2, Aa.q r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto L9
            Aa.q r3 = new Aa.q
            r3.<init>()
        L9:
            r0.<init>(r1, r2, r3)
            return
    }

    public static final /* synthetic */ Pj.h access$getLoadPage$p(com.apple.android.music.room2.PathRoomViewModel r0) {
            Pj.h<kotlin.Unit> r0 = r0.loadPage
            return r0
    }

    public static /* synthetic */ void getRoomUiStateFlow$annotations() {
            return
    }

    private final boolean isTrackRoom(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r5) {
            r4 = this;
            r4 = r5
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            boolean r0 = r4 instanceof java.util.Collection
            r1 = 0
            if (r0 == 0) goto L13
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L13
            r0 = r1
            goto L3e
        L13:
            java.util.Iterator r4 = r4.iterator()
            r0 = r1
        L18:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r4.next()
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            java.lang.String r2 = r2.getType()
            com.apple.android.music.mediaapi.models.Type r3 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r3 = r3.getType()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L18
            int r0 = r0 + 1
            if (r0 < 0) goto L39
            goto L18
        L39:
            p042bi.o.y()
            r4 = 0
            throw r4
        L3e:
            int r4 = r5.size()
            int r4 = r4 / 2
            if (r0 <= r4) goto L48
            r4 = 1
            return r4
        L48:
            return r1
    }

    public final Qj.x0<com.apple.android.music.room2.b> getRoomUiStateFlow() {
            r0 = this;
            Qj.x0<com.apple.android.music.room2.b> r0 = r0.roomUiStateFlow
            return r0
    }

    public java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> prepareEntities(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r4) {
            r3 = this;
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L40
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lc
            goto L40
        Lc:
            boolean r3 = r3.isTrackRoom(r4)
            if (r3 == 0) goto L3f
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r4 = r4.iterator()
        L1d:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L3e
            java.lang.Object r0 = r4.next()
            r1 = r0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            java.lang.String r1 = r1.getType()
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r2 = r2.getType()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L1d
            r3.add(r0)
            goto L1d
        L3e:
            return r3
        L3f:
            return r4
        L40:
            r3 = 0
            return r3
    }

    public final void reloadPage() {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.room2.PathRoomViewModel$b r1 = new com.apple.android.music.room2.PathRoomViewModel$b
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }
}

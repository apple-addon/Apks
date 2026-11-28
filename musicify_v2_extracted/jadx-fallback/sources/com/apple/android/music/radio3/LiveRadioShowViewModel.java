package com.apple.android.music.radio3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001dB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ1\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R#\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/apple/android/music/radio3/LiveRadioShowViewModel;", "Landroidx/lifecycle/b0;", "", "parentId", "<init>", "(Ljava/lang/String;)V", "", "delayMs", "", "scheduleRefresh", "(J)V", "", "paramsToAdd", "queryParams", "(Ljava/util/Map;)Ljava/util/Map;", "LPj/h;", "loadPage", "LPj/h;", "LNj/r0;", "refreshJob", "LNj/r0;", "LQj/x0;", "Lcom/apple/android/music/radio3/e;", "scheduleUiStateFlow", "LQj/x0;", "getScheduleUiStateFlow", "()LQj/x0;", "getScheduleUiStateFlow$annotations", "()V", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LiveRadioShowViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    private final Pj.h<kotlin.Unit> loadPage;
    private Nj.InterfaceC1721r0 refreshJob;
    private final Qj.x0<com.apple.android.music.radio3.e> scheduleUiStateFlow;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.lifecycle.e0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f48257a;

        public a(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f48257a = r1
                return
        }

        @Override // androidx.lifecycle.e0.c
        public final <T extends androidx.lifecycle.b0> T a(java.lang.Class<T> r1) {
                r0 = this;
                com.apple.android.music.radio3.LiveRadioShowViewModel r1 = new com.apple.android.music.radio3.LiveRadioShowViewModel
                java.lang.String r0 = r0.f48257a
                r1.<init>(r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.LiveRadioShowViewModel$scheduleRefresh$1", f = "LiveRadioShowViewModel.kt", l = {94, 95}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f48259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio3.LiveRadioShowViewModel f48260c;

        public b(long r1, com.apple.android.music.radio3.LiveRadioShowViewModel r3, kotlin.coroutines.Continuation<? super com.apple.android.music.radio3.LiveRadioShowViewModel.b> r4) {
                r0 = this;
                r0.f48259b = r1
                r0.f48260c = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.radio3.LiveRadioShowViewModel$b r3 = new com.apple.android.music.radio3.LiveRadioShowViewModel$b
                long r0 = r2.f48259b
                com.apple.android.music.radio3.LiveRadioShowViewModel r2 = r2.f48260c
                r3.<init>(r0, r2, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.radio3.LiveRadioShowViewModel$b r0 = (com.apple.android.music.radio3.LiveRadioShowViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f48258a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r6)
                goto L3b
            L10:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L18:
                p020ai.r.b(r6)
                goto L2a
            L1c:
                p020ai.r.b(r6)
                r5.f48258a = r3
                long r3 = r5.f48259b
                java.lang.Object r6 = Nj.S.b(r3, r5)
                if (r6 != r0) goto L2a
                goto L3a
            L2a:
                com.apple.android.music.radio3.LiveRadioShowViewModel r6 = r5.f48260c
                Pj.h r6 = com.apple.android.music.radio3.LiveRadioShowViewModel.access$getLoadPage$p(r6)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r5.f48258a = r2
                java.lang.Object r5 = r6.I(r1, r5)
                if (r5 != r0) goto L3b
            L3a:
                return r0
            L3b:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.LiveRadioShowViewModel$scheduleUiStateFlow$1", f = "LiveRadioShowViewModel.kt", l = {35}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48261a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio3.LiveRadioShowViewModel f48262b;

        public c(com.apple.android.music.radio3.LiveRadioShowViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.radio3.LiveRadioShowViewModel.c> r2) {
                r0 = this;
                r0.f48262b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.radio3.LiveRadioShowViewModel$c r1 = new com.apple.android.music.radio3.LiveRadioShowViewModel$c
                com.apple.android.music.radio3.LiveRadioShowViewModel r0 = r0.f48262b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super kotlin.Unit> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.radio3.LiveRadioShowViewModel$c r0 = (com.apple.android.music.radio3.LiveRadioShowViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f48261a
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
                com.apple.android.music.radio3.LiveRadioShowViewModel r4 = r3.f48262b
                Pj.h r4 = com.apple.android.music.radio3.LiveRadioShowViewModel.access$getLoadPage$p(r4)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r3.f48261a = r2
                java.lang.Object r3 = r4.I(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.LiveRadioShowViewModel$scheduleUiStateFlow$2$1", f = "LiveRadioShowViewModel.kt", l = {40, 45, 65, 80}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.radio3.e>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.radio3.e f48263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f48264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48265c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48266d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio3.LiveRadioShowViewModel f48267e;

        public d(com.apple.android.music.radio3.LiveRadioShowViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f48266d = r2
                r0.f48267e = r1
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.radio3.LiveRadioShowViewModel$d r0 = new com.apple.android.music.radio3.LiveRadioShowViewModel$d
                java.lang.String r1 = r2.f48266d
                com.apple.android.music.radio3.LiveRadioShowViewModel r2 = r2.f48267e
                r0.<init>(r2, r1, r4)
                r0.f48265c = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.radio3.e> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.radio3.LiveRadioShowViewModel$d r0 = (com.apple.android.music.radio3.LiveRadioShowViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
                r18 = this;
                r0 = r18
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f48264b
                com.apple.android.music.radio3.LiveRadioShowViewModel r3 = r0.f48267e
                r4 = 1
                r5 = 4
                r6 = 3
                r7 = 2
                r8 = 0
                if (r2 == 0) goto L3d
                if (r2 == r4) goto L38
                if (r2 == r7) goto L2b
                if (r2 == r6) goto L20
                if (r2 != r5) goto L18
                goto L38
            L18:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L20:
                com.apple.android.music.radio3.e r2 = r0.f48263a
                java.lang.Object r4 = r0.f48265c
                Qj.h r4 = (Qj.InterfaceC1833h) r4
                p020ai.r.b(r19)     // Catch: java.lang.Exception -> L163
                goto L126
            L2b:
                java.lang.Object r2 = r0.f48265c
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r19)     // Catch: java.lang.Exception -> L35
                r7 = r19
                goto L6f
            L35:
                r4 = r2
                goto L163
            L38:
                p020ai.r.b(r19)
                goto L175
            L3d:
                p020ai.r.b(r19)
                java.lang.Object r2 = r0.f48265c
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                java.lang.String r9 = r0.f48266d
                if (r9 != 0) goto L57
                com.apple.android.music.radio3.e$a r3 = new com.apple.android.music.radio3.e$a
                r3.<init>(r8)
                r0.f48264b = r4
                java.lang.Object r0 = r2.emit(r3, r0)
                if (r0 != r1) goto L175
                goto L174
            L57:
                w9.a r10 = E.a.h()     // Catch: java.lang.Exception -> L35
                java.lang.String r11 = "stations"
                java.util.Map r12 = com.apple.android.music.radio3.LiveRadioShowViewModel.queryParams$default(r3, r8, r4, r8)     // Catch: java.lang.Exception -> L35
                r0.f48265c = r2     // Catch: java.lang.Exception -> L35
                r0.f48264b = r7     // Catch: java.lang.Exception -> L35
                w9.Q r10 = (p455w9.Q) r10     // Catch: java.lang.Exception -> L35
                java.lang.Object r7 = r10.b0(r0, r11, r9, r12)     // Catch: java.lang.Exception -> L35
                if (r7 != r1) goto L6f
                goto L174
            L6f:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7     // Catch: java.lang.Exception -> L35
                if (r7 == 0) goto L101
                com.apple.android.music.mediaapi.models.Error[] r9 = r7.getErrors()     // Catch: java.lang.Exception -> L35
                if (r9 == 0) goto L7c
                int r9 = r9.length     // Catch: java.lang.Exception -> L35
                if (r9 != 0) goto L101
            L7c:
                com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getData()     // Catch: java.lang.Exception -> L35
                if (r7 == 0) goto L89
                java.lang.Object r7 = p042bi.n.S(r7)     // Catch: java.lang.Exception -> L35
                com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7     // Catch: java.lang.Exception -> L35
                goto L8a
            L89:
                r7 = r8
            L8a:
                r9 = 0
                if (r7 == 0) goto Ldd
                java.util.Map r10 = r7.getRelationships()     // Catch: java.lang.Exception -> L35
                if (r10 == 0) goto Ldd
                java.lang.String r11 = "events"
                java.lang.Object r10 = r10.get(r11)     // Catch: java.lang.Exception -> L35
                com.apple.android.music.mediaapi.models.internals.Relationship r10 = (com.apple.android.music.mediaapi.models.internals.Relationship) r10     // Catch: java.lang.Exception -> L35
                if (r10 == 0) goto Ldd
                com.apple.android.music.mediaapi.models.MediaEntity[] r10 = r10.getEntities()     // Catch: java.lang.Exception -> L35
                if (r10 == 0) goto Ldd
                java.util.ArrayList r11 = new java.util.ArrayList     // Catch: java.lang.Exception -> L35
                r11.<init>()     // Catch: java.lang.Exception -> L35
                int r12 = r10.length     // Catch: java.lang.Exception -> L35
                r13 = r9
            Laa:
                if (r13 >= r12) goto Ld4
                r14 = r10[r13]     // Catch: java.lang.Exception -> L35
                com.apple.android.music.mediaapi.models.internals.Attributes r15 = r14.getAttributes()     // Catch: java.lang.Exception -> L35
                if (r15 == 0) goto Lca
                java.lang.String r15 = r15.getEndTime()     // Catch: java.lang.Exception -> L35
                if (r15 == 0) goto Lca
                java.time.Instant r15 = java.time.Instant.parse(r15)     // Catch: java.lang.Exception -> L35
                if (r15 != 0) goto Lc1
                goto Lca
            Lc1:
                java.time.Instant r4 = java.time.Instant.now()     // Catch: java.lang.Exception -> L35
                boolean r4 = r4.isBefore(r15)     // Catch: java.lang.Exception -> L35
                goto Lcb
            Lca:
                r4 = r9
            Lcb:
                if (r4 == 0) goto Ld0
                r11.add(r14)     // Catch: java.lang.Exception -> L35
            Ld0:
                int r13 = r13 + 1
                r4 = 1
                goto Laa
            Ld4:
                com.apple.android.music.mediaapi.models.MediaEntity[] r4 = new com.apple.android.music.mediaapi.models.MediaEntity[r9]     // Catch: java.lang.Exception -> L35
                java.lang.Object[] r4 = r11.toArray(r4)     // Catch: java.lang.Exception -> L35
                com.apple.android.music.mediaapi.models.MediaEntity[] r4 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r4     // Catch: java.lang.Exception -> L35
                goto Lde
            Ldd:
                r4 = r8
            Lde:
                if (r4 == 0) goto Lec
                int r10 = r4.length     // Catch: java.lang.Exception -> L35
                if (r10 != 0) goto Le5
                r10 = 1
                goto Le6
            Le5:
                r10 = r9
            Le6:
                if (r10 == 0) goto Le9
                goto Lec
            Le9:
                r16 = r9
                goto Lee
            Lec:
                r16 = 1
            Lee:
                if (r16 == 0) goto Lf6
                com.apple.android.music.radio3.e$a r4 = new com.apple.android.music.radio3.e$a     // Catch: java.lang.Exception -> L35
                r4.<init>(r8)     // Catch: java.lang.Exception -> L35
                goto L114
            Lf6:
                com.apple.android.music.radio3.e$c r9 = new com.apple.android.music.radio3.e$c     // Catch: java.lang.Exception -> L35
                java.util.List r4 = p042bi.n.m0(r4)     // Catch: java.lang.Exception -> L35
                r9.<init>(r7, r4)     // Catch: java.lang.Exception -> L35
                r4 = r9
                goto L114
            L101:
                com.apple.android.music.radio3.e$a r4 = new com.apple.android.music.radio3.e$a     // Catch: java.lang.Exception -> L35
                if (r7 == 0) goto L110
                com.apple.android.music.mediaapi.models.Error[] r7 = r7.getErrors()     // Catch: java.lang.Exception -> L35
                if (r7 == 0) goto L110
                java.util.List r7 = p042bi.n.m0(r7)     // Catch: java.lang.Exception -> L35
                goto L111
            L110:
                r7 = r8
            L111:
                r4.<init>(r7)     // Catch: java.lang.Exception -> L35
            L114:
                r0.f48265c = r2     // Catch: java.lang.Exception -> L35
                r0.f48263a = r4     // Catch: java.lang.Exception -> L35
                r0.f48264b = r6     // Catch: java.lang.Exception -> L35
                java.lang.Object r6 = r2.emit(r4, r0)     // Catch: java.lang.Exception -> L35
                if (r6 != r1) goto L121
                goto L174
            L121:
                r17 = r4
                r4 = r2
                r2 = r17
            L126:
                boolean r6 = r2 instanceof com.apple.android.music.radio3.e.c     // Catch: java.lang.Exception -> L163
                if (r6 == 0) goto L175
                com.apple.android.music.radio3.e$c r2 = (com.apple.android.music.radio3.e.c) r2     // Catch: java.lang.Exception -> L163
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r2.f48317b     // Catch: java.lang.Exception -> L163
                java.lang.Object r2 = p042bi.v.d0(r2)     // Catch: java.lang.Exception -> L163
                com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2     // Catch: java.lang.Exception -> L163
                if (r2 == 0) goto L160
                com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()     // Catch: java.lang.Exception -> L163
                if (r2 == 0) goto L160
                java.lang.String r2 = r2.getEndTime()     // Catch: java.lang.Exception -> L163
                if (r2 != 0) goto L143
                goto L160
            L143:
                java.time.Instant r6 = java.time.Instant.now()     // Catch: java.lang.Exception -> L15d
                java.time.Instant r2 = java.time.Instant.parse(r2)     // Catch: java.lang.Exception -> L15d
                java.time.Duration r2 = java.time.Duration.between(r6, r2)     // Catch: java.lang.Exception -> L15d
                long r6 = r2.toMillis()     // Catch: java.lang.Exception -> L15d
                r9 = 0
                int r2 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
                if (r2 <= 0) goto L175
                com.apple.android.music.radio3.LiveRadioShowViewModel.access$scheduleRefresh(r3, r6)     // Catch: java.lang.Exception -> L163
                goto L175
            L15d:
                kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L163
                return r0
            L160:
                kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L163
                return r0
            L163:
                com.apple.android.music.radio3.e$a r2 = new com.apple.android.music.radio3.e$a
                r2.<init>(r8)
                r0.f48265c = r8
                r0.f48263a = r8
                r0.f48264b = r5
                java.lang.Object r0 = r4.emit(r2, r0)
                if (r0 != r1) goto L175
            L174:
                return r1
            L175:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.LiveRadioShowViewModel$special$$inlined$flatMapLatest$1", f = "LiveRadioShowViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.radio3.e>, kotlin.Unit, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f48269b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48270c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48271d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio3.LiveRadioShowViewModel f48272e;

        public e(com.apple.android.music.radio3.LiveRadioShowViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f48271d = r2
                r0.f48272e = r1
                r1 = 3
                r0.<init>(r1, r3)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.radio3.e> r3, kotlin.Unit r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
                r2 = this;
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                com.apple.android.music.radio3.LiveRadioShowViewModel$e r0 = new com.apple.android.music.radio3.LiveRadioShowViewModel$e
                com.apple.android.music.radio3.LiveRadioShowViewModel r1 = r2.f48272e
                java.lang.String r2 = r2.f48271d
                r0.<init>(r1, r2, r5)
                r0.f48269b = r3
                r0.f48270c = r4
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r2 = r0.invokeSuspend(r2)
                return r2
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f48268a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L36
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                Qj.h r7 = r6.f48269b
                java.lang.Object r1 = r6.f48270c
                kotlin.Unit r1 = (kotlin.Unit) r1
                com.apple.android.music.radio3.LiveRadioShowViewModel$d r1 = new com.apple.android.music.radio3.LiveRadioShowViewModel$d
                com.apple.android.music.radio3.LiveRadioShowViewModel r3 = r6.f48272e
                r4 = 0
                java.lang.String r5 = r6.f48271d
                r1.<init>(r3, r5, r4)
                Qj.m0 r3 = new Qj.m0
                r3.<init>(r1)
                r6.f48268a = r2
                java.lang.Object r6 = com.apple.android.music.library3.Q0.q(r7, r3, r6)
                if (r6 != r0) goto L36
                return r0
            L36:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    public LiveRadioShowViewModel(java.lang.String r5) {
            r4 = this;
            r4.<init>()
            r0 = -1
            r1 = 0
            r2 = 6
            Pj.c r0 = Pj.k.a(r0, r2, r1)
            r4.loadPage = r0
            Qj.c r0 = com.apple.android.music.library3.Q0.D(r0)
            com.apple.android.music.radio3.LiveRadioShowViewModel$c r2 = new com.apple.android.music.radio3.LiveRadioShowViewModel$c
            r2.<init>(r4, r1)
            Qj.y r3 = new Qj.y
            r3.<init>(r0, r2)
            com.apple.android.music.radio3.LiveRadioShowViewModel$e r0 = new com.apple.android.music.radio3.LiveRadioShowViewModel$e
            r0.<init>(r4, r5, r1)
            Rj.k r5 = com.apple.android.music.library3.Q0.H(r3, r0)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            r1 = 2
            Qj.w0 r1 = Qj.u0.a.a(r1)
            com.apple.android.music.radio3.e$b r2 = com.apple.android.music.radio3.e.b.f48315a
            Qj.l0 r5 = com.apple.android.music.library3.Q0.E(r5, r0, r1, r2)
            r4.scheduleUiStateFlow = r5
            return
    }

    public static final /* synthetic */ Pj.h access$getLoadPage$p(com.apple.android.music.radio3.LiveRadioShowViewModel r0) {
            Pj.h<kotlin.Unit> r0 = r0.loadPage
            return r0
    }

    public static final /* synthetic */ void access$scheduleRefresh(com.apple.android.music.radio3.LiveRadioShowViewModel r0, long r1) {
            r0.scheduleRefresh(r1)
            return
    }

    public static /* synthetic */ void getScheduleUiStateFlow$annotations() {
            return
    }

    private final java.util.Map<java.lang.String, java.lang.String> queryParams(java.util.Map<java.lang.String, java.lang.String> r6) {
            r5 = this;
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r0 = "platform"
            java.lang.String r1 = "android"
            r5.<init>(r0, r1)
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "extend[stations]"
            java.lang.String r2 = "editorialArtwork"
            r0.<init>(r1, r2)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "include[stations]"
            java.lang.String r3 = "events"
            r1.<init>(r2, r3)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "art[url]"
            java.lang.String r4 = "c"
            r2.<init>(r3, r4)
            kotlin.Pair[] r5 = new kotlin.Pair[]{r5, r0, r1, r2}
            java.util.HashMap r5 = p042bi.H.r(r5)
            r5.putAll(r6)
            return r5
    }

    public static /* synthetic */ java.util.Map queryParams$default(com.apple.android.music.radio3.LiveRadioShowViewModel r0, java.util.Map r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            bi.y r1 = p042bi.y.f36259a
        L6:
            java.util.Map r0 = r0.queryParams(r1)
            return r0
    }

    private final void scheduleRefresh(long r4) {
            r3 = this;
            Nj.r0 r0 = r3.refreshJob
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)
        L8:
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.radio3.LiveRadioShowViewModel$b r2 = new com.apple.android.music.radio3.LiveRadioShowViewModel$b
            r2.<init>(r4, r3, r1)
            r4 = 3
            Nj.J0 r4 = Nj.C1699g.c(r0, r1, r1, r2, r4)
            r3.refreshJob = r4
            return
    }

    public final Qj.x0<com.apple.android.music.radio3.e> getScheduleUiStateFlow() {
            r0 = this;
            Qj.x0<com.apple.android.music.radio3.e> r0 = r0.scheduleUiStateFlow
            return r0
    }
}

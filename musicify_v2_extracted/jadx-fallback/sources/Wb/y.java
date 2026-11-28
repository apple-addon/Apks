package Wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsState$animateTo$2", f = "SwipeActionsState.kt", l = {437}, m = "invokeSuspend")
public final class y extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f24975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Wb.A f24976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f24977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f24978e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsState$animateTo$2$job$1", f = "SwipeActionsState.kt", l = {426, 428}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Wb.A f24980b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f24981c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ float f24982d;

        public a(Wb.A r1, float r2, float r3, kotlin.coroutines.Continuation<? super Wb.y.a> r4) {
                r0 = this;
                r0.f24980b = r1
                r0.f24981c = r2
                r0.f24982d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                Wb.y$a r3 = new Wb.y$a
                float r0 = r2.f24981c
                float r1 = r2.f24982d
                Wb.A r2 = r2.f24980b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Wb.y$a r0 = (Wb.y.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f24979a
                r2 = 2
                r3 = 1
                Wb.A r4 = r11.f24980b
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p020ai.r.b(r12)
                goto L5a
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1a:
                p020ai.r.b(r12)
                goto L37
            L1e:
                p020ai.r.b(r12)
                I.c<java.lang.Float, I.o> r12 = r4.l
                z0.z0 r1 = r4.f24848e
                float r1 = r1.a()
                java.lang.Float r5 = new java.lang.Float
                r5.<init>(r1)
                r11.f24979a = r3
                java.lang.Object r12 = r12.e(r5, r11)
                if (r12 != r0) goto L37
                goto L59
            L37:
                I.c<java.lang.Float, I.o> r5 = r4.l
                java.lang.Float r6 = new java.lang.Float
                float r12 = r11.f24981c
                r6.<init>(r12)
                r12 = 0
                r1 = 0
                float r3 = r11.f24982d
                r7 = 5
                I.l0 r7 = I.C1251m.e(r12, r3, r1, r7)
                G7.f r8 = new G7.f
                r12 = 1
                r8.<init>(r4, r12)
                r11.f24979a = r2
                r10 = 4
                r9 = r11
                java.lang.Object r11 = I.C1231c.c(r5, r6, r7, r8, r9, r10)
                if (r11 != r0) goto L5a
            L59:
                return r0
            L5a:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    public y(Wb.A r1, float r2, float r3, kotlin.coroutines.Continuation<? super Wb.y> r4) {
            r0 = this;
            r0.f24976c = r1
            r0.f24977d = r2
            r0.f24978e = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            Wb.y r0 = new Wb.y
            float r1 = r3.f24977d
            float r2 = r3.f24978e
            Wb.A r3 = r3.f24976c
            r0.<init>(r3, r1, r2, r5)
            r0.f24975b = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Wb.y r0 = (Wb.y) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f24974a
            r2 = 0
            r3 = 1
            Wb.A r4 = r8.f24976c
            if (r1 == 0) goto L1e
            if (r1 != r3) goto L16
            java.lang.Object r8 = r8.f24975b
            Nj.r0 r8 = (Nj.InterfaceC1721r0) r8
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L14
            goto L41
        L14:
            r9 = move-exception
            goto L5e
        L16:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1e:
            p020ai.r.b(r9)
            java.lang.Object r9 = r8.f24975b
            Nj.G r9 = (Nj.G) r9
            Wb.y$a r1 = new Wb.y$a
            float r5 = r8.f24977d
            float r6 = r8.f24978e
            r1.<init>(r4, r5, r6, r2)
            r5 = 3
            Nj.J0 r9 = Nj.C1699g.c(r9, r2, r2, r1, r5)
            r4.f24855m = r9
            r8.f24975b = r9     // Catch: java.lang.Throwable -> L5c
            r8.f24974a = r3     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r8 = r9.L(r8)     // Catch: java.lang.Throwable -> L5c
            if (r8 != r0) goto L40
            return r0
        L40:
            r8 = r9
        L41:
            Nj.J0 r9 = r4.f24855m
            if (r9 != r8) goto L47
            r4.f24855m = r2
        L47:
            boolean r8 = r8.e0()
            if (r8 != 0) goto L50
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L50:
            java.util.concurrent.CancellationException r8 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "animateTo(): swipe animation interrupted"
            r8.<init>(r9)
            throw r8
        L58:
            r7 = r9
            r9 = r8
            r8 = r7
            goto L5e
        L5c:
            r8 = move-exception
            goto L58
        L5e:
            Nj.J0 r0 = r4.f24855m
            if (r0 != r8) goto L64
            r4.f24855m = r2
        L64:
            throw r9
    }
}

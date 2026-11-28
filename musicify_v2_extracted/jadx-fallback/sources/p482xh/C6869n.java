package p482xh;

/* JADX INFO: renamed from: xh.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableState$anchoredDrag$4", f = "AnchoredDraggable.kt", l = {575}, m = "invokeSuspend")
public final class C6869n extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f84057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p482xh.C6870o<java.lang.Object> f84058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f84059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p482xh.C6861f f84060d;

    /* JADX INFO: renamed from: xh.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Pair<? extends p482xh.Y<java.lang.Object>, java.lang.Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p482xh.C6870o<java.lang.Object> f84061a;

        public a(p482xh.C6870o<java.lang.Object> r1) {
                r0 = this;
                r0.f84061a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Pair<? extends p482xh.Y<java.lang.Object>, java.lang.Object> invoke() {
                r2 = this;
                xh.o<java.lang.Object> r2 = r2.f84061a
                xh.Y r0 = r2.e()
                z0.M r2 = r2.f84073h
                java.lang.Object r2 = r2.getValue()
                kotlin.Pair r1 = new kotlin.Pair
                r1.<init>(r0, r2)
                return r1
        }
    }

    /* JADX INFO: renamed from: xh.n$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableState$anchoredDrag$4$2", f = "AnchoredDraggable.kt", l = {578}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<kotlin.Pair<? extends p482xh.Y<java.lang.Object>, java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f84062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f84063b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p482xh.C6861f f84064c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p482xh.C6870o<java.lang.Object> f84065d;

        public b(p482xh.C6861f r1, p482xh.C6870o r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f84064c = r1
                r0.f84065d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                xh.n$b r0 = new xh.n$b
                xh.f r1 = r2.f84064c
                xh.o<java.lang.Object> r2 = r2.f84065d
                r0.<init>(r1, r2, r4)
                r0.f84063b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(kotlin.Pair<? extends p482xh.Y<java.lang.Object>, java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.Pair r1 = (kotlin.Pair) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                xh.n$b r0 = (p482xh.C6869n.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f84062a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L35
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.f84063b
                kotlin.Pair r5 = (kotlin.Pair) r5
                java.lang.Object r1 = r5.component1()
                xh.Y r1 = (p482xh.Y) r1
                java.lang.Object r5 = r5.component2()
                xh.o<java.lang.Object> r3 = r4.f84065d
                xh.o$a r3 = r3.f84078n
                r4.f84062a = r2
                xh.f r2 = r4.f84064c
                java.lang.Object r4 = r2.invoke(r3, r1, r5, r4)
                if (r4 != r0) goto L35
                return r0
            L35:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public C6869n(p482xh.C6870o r1, java.lang.Object r2, p482xh.C6861f r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f84058b = r1
            r0.f84059c = r2
            r0.f84060d = r3
            r1 = 1
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
            r3 = this;
            xh.n r0 = new xh.n
            xh.f r1 = r3.f84060d
            xh.o<java.lang.Object> r2 = r3.f84058b
            java.lang.Object r3 = r3.f84059c
            r0.<init>(r2, r3, r1, r4)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            xh.n r0 = (p482xh.C6869n) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f84057a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r7)
            goto L37
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            xh.o<java.lang.Object> r7 = r6.f84058b
            z0.C0 r1 = r7.l
            java.lang.Object r3 = r6.f84059c
            r1.setValue(r3)
            xh.n$a r1 = new xh.n$a
            r1.<init>(r7)
            xh.n$b r3 = new xh.n$b
            xh.f r4 = r6.f84060d
            r5 = 0
            r3.<init>(r4, r7, r5)
            r6.f84057a = r2
            java.lang.Object r6 = com.google.android.gms.internal.measurement.C4609h0.b(r1, r3, r6)
            if (r6 != r0) goto L37
            return r0
        L37:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}

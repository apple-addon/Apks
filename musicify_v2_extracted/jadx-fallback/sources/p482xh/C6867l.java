package p482xh;

/* JADX INFO: renamed from: xh.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableState$anchoredDrag$2", f = "AnchoredDraggable.kt", l = {528}, m = "invokeSuspend")
public final class C6867l extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f84045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p482xh.C6870o<java.lang.Object> f84046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p482xh.C6871p f84047c;

    /* JADX INFO: renamed from: xh.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<p482xh.Y<java.lang.Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p482xh.C6870o<java.lang.Object> f84048a;

        public a(p482xh.C6870o<java.lang.Object> r1) {
                r0 = this;
                r0.f84048a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p482xh.Y<java.lang.Object> invoke() {
                r0 = this;
                xh.o<java.lang.Object> r0 = r0.f84048a
                xh.Y r0 = r0.e()
                return r0
        }
    }

    /* JADX INFO: renamed from: xh.l$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableState$anchoredDrag$2$2", f = "AnchoredDraggable.kt", l = {529}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<p482xh.Y<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f84049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f84050b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p482xh.C6871p f84051c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p482xh.C6870o<java.lang.Object> f84052d;

        public b(kotlin.coroutines.Continuation r1, p482xh.C6871p r2, p482xh.C6870o r3) {
                r0 = this;
                r0.f84051c = r2
                r0.f84052d = r3
                r2 = 2
                r0.<init>(r2, r1)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                xh.l$b r0 = new xh.l$b
                xh.p r1 = r2.f84051c
                xh.o<java.lang.Object> r2 = r2.f84052d
                r0.<init>(r4, r1, r2)
                r0.f84050b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(p482xh.Y<java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                xh.Y r1 = (p482xh.Y) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                xh.l$b r0 = (p482xh.C6867l.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f84049a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L2b
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.f84050b
                xh.Y r4 = (p482xh.Y) r4
                xh.o<java.lang.Object> r1 = r3.f84052d
                xh.o$a r1 = r1.f84078n
                r3.f84049a = r2
                xh.p r2 = r3.f84051c
                java.lang.Object r3 = r2.invoke(r1, r4, r3)
                if (r3 != r0) goto L2b
                return r0
            L2b:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public C6867l(kotlin.coroutines.Continuation r1, p482xh.C6871p r2, p482xh.C6870o r3) {
            r0 = this;
            r0.f84046b = r3
            r0.f84047c = r2
            r2 = 1
            r0.<init>(r2, r1)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            xh.l r0 = new xh.l
            xh.o<java.lang.Object> r1 = r2.f84046b
            xh.p r2 = r2.f84047c
            r0.<init>(r3, r2, r1)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            xh.l r0 = (p482xh.C6867l) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f84045a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r7)
            goto L30
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            xh.l$a r7 = new xh.l$a
            xh.o<java.lang.Object> r1 = r6.f84046b
            r7.<init>(r1)
            xh.l$b r3 = new xh.l$b
            xh.p r4 = r6.f84047c
            r5 = 0
            r3.<init>(r5, r4, r1)
            r6.f84045a = r2
            java.lang.Object r6 = com.google.android.gms.internal.measurement.C4609h0.b(r7, r3, r6)
            if (r6 != r0) goto L30
            return r0
        L30:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}

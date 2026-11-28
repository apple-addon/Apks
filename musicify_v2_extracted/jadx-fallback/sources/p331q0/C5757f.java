package p331q0;

/* JADX INFO: renamed from: q0.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$2", f = "AnchoredDraggable.kt", l = {524}, m = "invokeSuspend", v = 1)
public final class C5757f extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f69158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p331q0.C5765j<java.lang.Object> f69159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p331q0.C5761h f69160c;

    /* JADX INFO: renamed from: q0.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$2$2", f = "AnchoredDraggable.kt", l = {525}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<p331q0.J<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f69161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f69162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p331q0.C5761h f69163c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p331q0.C5765j<java.lang.Object> f69164d;

        public a(kotlin.coroutines.Continuation r1, p331q0.C5761h r2, p331q0.C5765j r3) {
                r0 = this;
                r0.f69163c = r2
                r0.f69164d = r3
                r2 = 2
                r0.<init>(r2, r1)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                q0.f$a r0 = new q0.f$a
                q0.h r1 = r2.f69163c
                q0.j<java.lang.Object> r2 = r2.f69164d
                r0.<init>(r4, r1, r2)
                r0.f69162b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(p331q0.J<java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                q0.J r1 = (p331q0.J) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                q0.f$a r0 = (p331q0.C5757f.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f69161a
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
                java.lang.Object r4 = r3.f69162b
                q0.J r4 = (p331q0.J) r4
                q0.j<java.lang.Object> r1 = r3.f69164d
                q0.g r1 = r1.f69211k
                r3.f69161a = r2
                q0.h r2 = r3.f69163c
                java.lang.Object r3 = r2.invoke(r1, r4, r3)
                if (r3 != r0) goto L2b
                return r0
            L2b:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public C5757f(kotlin.coroutines.Continuation r1, p331q0.C5761h r2, p331q0.C5765j r3) {
            r0 = this;
            r0.f69159b = r3
            r0.f69160c = r2
            r2 = 1
            r0.<init>(r2, r1)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            q0.f r0 = new q0.f
            q0.j<java.lang.Object> r1 = r2.f69159b
            q0.h r2 = r2.f69160c
            r0.<init>(r3, r2, r1)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            q0.f r0 = (p331q0.C5757f) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f69158a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r7)
            goto L31
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            K.l1 r7 = new K.l1
            q0.j<java.lang.Object> r1 = r6.f69159b
            r3 = 5
            r7.<init>(r1, r3)
            q0.f$a r3 = new q0.f$a
            q0.h r4 = r6.f69160c
            r5 = 0
            r3.<init>(r5, r4, r1)
            r6.f69158a = r2
            java.lang.Object r6 = Re.C1906e.b(r7, r3, r6)
            if (r6 != r0) goto L31
            return r0
        L31:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}

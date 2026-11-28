package Qj;

/* JADX INFO: renamed from: Qj.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1823b<T> extends Qj.C1827d<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p150gi.i f16064e;

    /* JADX INFO: renamed from: Qj.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.CallbackFlowBuilder", f = "Builders.kt", l = {330}, m = "collectTo")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Pj.t f16065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f16066b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Qj.C1823b<T> f16067c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f16068d;

        public a(Qj.C1823b r1, p150gi.c r2) {
                r0 = this;
                r0.f16067c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f16066b = r2
                int r2 = r1.f16068d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f16068d = r2
                Qj.b<T> r2 = r1.f16067c
                r0 = 0
                java.lang.Object r1 = r2.f(r0, r1)
                return r1
        }
    }

    public C1823b(p308oi.p<? super Pj.t<? super T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1, p108ei.e r2, int r3, Pj.a r4) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            gi.i r1 = (p150gi.i) r1
            r0.f16064e = r1
            return
    }

    @Override // Qj.C1827d, Rj.g
    public final java.lang.Object f(Pj.t<? super T> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r4 = this;
            boolean r0 = r6 instanceof Qj.C1823b.a
            if (r0 == 0) goto L13
            r0 = r6
            Qj.b$a r0 = (Qj.C1823b.a) r0
            int r1 = r0.f16068d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16068d = r1
            goto L1a
        L13:
            Qj.b$a r0 = new Qj.b$a
            gi.c r6 = (p150gi.c) r6
            r0.<init>(r4, r6)
        L1a:
            java.lang.Object r6 = r0.f16066b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f16068d
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            Pj.t r5 = r0.f16065a
            p020ai.r.b(r6)
            goto L41
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r6)
            r0.f16065a = r5
            r0.f16068d = r3
            java.lang.Object r4 = super.f(r5, r0)
            if (r4 != r1) goto L41
            return r1
        L41:
            boolean r4 = r5.J()
            if (r4 == 0) goto L4a
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L4a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r4.<init>(r5)
            throw r4
    }

    @Override // Qj.C1827d, Rj.g
    public final Rj.g<T> g(p108ei.e r2, int r3, Pj.a r4) {
            r1 = this;
            Qj.b r0 = new Qj.b
            gi.i r1 = r1.f16064e
            r0.<init>(r1, r2, r3, r4)
            return r0
    }
}

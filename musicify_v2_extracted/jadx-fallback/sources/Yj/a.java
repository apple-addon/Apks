package Yj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.q<Yj.b, Yj.f<?>, java.lang.Object, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Yj.a f27430a = null;

    static {
            Yj.a r0 = new Yj.a
            java.lang.String r4 = "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V"
            r5 = 0
            r1 = 3
            java.lang.Class<Yj.b> r2 = Yj.b.class
            java.lang.String r3 = "register"
            r0.<init>(r1, r2, r3, r4, r5)
            Yj.a.f27430a = r0
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(Yj.b r5, Yj.f<?> r6, java.lang.Object r7) {
            r4 = this;
            Yj.b r5 = (Yj.b) r5
            Yj.f r6 = (Yj.f) r6
            long r0 = r5.f27431a
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 > 0) goto L12
            kotlin.Unit r4 = kotlin.Unit.f62964a
            r6.b(r4)
            goto L2b
        L12:
            J4.P1 r4 = new J4.P1
            r7 = 3
            r4.<init>(r6, r7, r5)
            java.lang.String r5 = "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>"
            kotlin.jvm.internal.l.e(r6, r5)
            Yj.d r6 = (Yj.d) r6
            ei.e r5 = r6.f27436a
            Nj.P r7 = Nj.S.d(r5)
            Nj.a0 r4 = r7.h(r0, r4, r5)
            r6.f27438c = r4
        L2b:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}

package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P1 implements p308oi.q<H.U, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p200j8.C, kotlin.Unit> f62125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p200j8.C, kotlin.Unit> f62126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p200j8.C f62127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p200j8.C f62128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<U0.d> f62129e;

    public P1(p308oi.l<? super p200j8.C, kotlin.Unit> r1, p308oi.l<? super p200j8.C, kotlin.Unit> r2, p200j8.C r3, p200j8.C r4, p506z0.InterfaceC7000t0<U0.d> r5) {
            r0 = this;
            r0.<init>()
            r0.f62125a = r1
            r0.f62126b = r2
            r0.f62127c = r3
            r0.f62128d = r4
            r0.f62129e = r5
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(H.U r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r7 = this;
            H.U r8 = (H.U) r8
            r5 = r9
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r10 = (java.lang.Number) r10
            r10.intValue()
            java.lang.String r9 = "$this$AnimatedVisibility"
            kotlin.jvm.internal.l.g(r8, r9)
            z0.t0<U0.d> r8 = r7.f62129e
            java.lang.Object r8 = r8.getValue()
            U0.d r8 = (U0.d) r8
            long r8 = r8.d()
            r10 = 32
            long r8 = r8 >> r10
            int r8 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r8)
            r9 = 2
            float r9 = (float) r9
            float r3 = r8 / r9
            j8.C r4 = r7.f62128d
            r6 = 0
            oi.l<j8.C, kotlin.Unit> r0 = r7.f62125a
            oi.l<j8.C, kotlin.Unit> r1 = r7.f62126b
            j8.C r2 = r7.f62127c
            p221k8.G1.a(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}

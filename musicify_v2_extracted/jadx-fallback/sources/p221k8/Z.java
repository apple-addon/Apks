package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<p200j8.x> f62291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6472p1 f62292b;

    public Z(p506z0.InterfaceC7000t0 r1, p446w0.C6472p1 r2) {
            r0 = this;
            r0.<init>()
            r0.f62291a = r1
            r0.f62292b = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
            r1 = this;
            U.d r2 = (U.InterfaceC2404d) r2
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.String r0 = "$this$item"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = r4 & 17
            r4 = 16
            if (r2 != r4) goto L20
            boolean r2 = r3.j()
            if (r2 != 0) goto L1c
            goto L20
        L1c:
            r3.I()
            goto L28
        L20:
            w0.p1 r2 = r1.f62292b
            z0.t0<j8.x> r1 = r1.f62291a
            r4 = 0
            p221k8.C5180d0.b(r1, r2, r3, r4)
        L28:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}

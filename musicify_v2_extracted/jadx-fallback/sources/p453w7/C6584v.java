package p453w7;

/* JADX INFO: renamed from: w7.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6584v implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f80565a;

    public C6584v(H0.h r1) {
            r0 = this;
            r0.<init>()
            r0.f80565a = r1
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
            goto L2a
        L20:
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            H0.h r1 = r1.f80565a
            r1.invoke(r3, r2)
        L2a:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}

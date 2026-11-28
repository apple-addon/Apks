package p493y7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class s implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f85055a;

    public s(H0.h r1) {
            r0 = this;
            r0.<init>()
            r0.f85055a = r1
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
            r0 = r4 & 6
            if (r0 != 0) goto L1d
            boolean r0 = r3.O(r2)
            if (r0 == 0) goto L1b
            r0 = 4
            goto L1c
        L1b:
            r0 = 2
        L1c:
            r4 = r4 | r0
        L1d:
            r4 = r4 & 19
            r0 = 18
            if (r4 != r0) goto L2e
            boolean r4 = r3.j()
            if (r4 != 0) goto L2a
            goto L2e
        L2a:
            r3.I()
            goto L3e
        L2e:
            O0.i$a r4 = O0.i.a.f14365a
            O0.i r2 = U.InterfaceC2404d.b(r2, r4)
            r4 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            H0.h r1 = r1.f85055a
            r1.invoke(r2, r3, r4)
        L3e:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}

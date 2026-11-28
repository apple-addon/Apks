package Ri;

/* JADX INFO: renamed from: Ri.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2029h implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f18386b;

    public /* synthetic */ C2029h(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18385a = r2
            r0.f18386b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            int r0 = r5.f18385a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            java.lang.Object r5 = r5.f18386b
            oi.a r5 = (p308oi.a) r5
            r5.invoke()
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Lf:
            java.lang.Object r5 = r5.f18386b
            Ri.i r5 = (Ri.C2030i) r5
            Ui.a r0 = r5.f18389b
            java.util.ArrayList r0 = r0.getArguments()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L22:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L49
            java.lang.Object r2 = r0.next()
            Ui.b r2 = (Ui.InterfaceC2501b) r2
            dj.f r3 = r2.getName()
            if (r3 != 0) goto L36
            dj.f r3 = Ni.B.f13454b
        L36:
            ij.g r2 = r5.d(r2)
            if (r2 == 0) goto L42
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r3, r2)
            goto L43
        L42:
            r4 = 0
        L43:
            if (r4 == 0) goto L22
            r1.add(r4)
            goto L22
        L49:
            java.util.Map r5 = p042bi.H.y(r1)
            return r5
    }
}

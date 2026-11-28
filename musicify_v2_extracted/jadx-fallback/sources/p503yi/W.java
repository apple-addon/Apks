package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f85693b;

    public /* synthetic */ W(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f85692a = r2
            r0.f85693b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r7 = this;
            int r0 = r7.f85692a
            switch(r0) {
                case 0: goto L45;
                default: goto L5;
            }
        L5:
            java.lang.Object r7 = r7.f85693b
            z0.I0 r7 = (p506z0.I0) r7
            java.util.ArrayList r0 = r7.f85888a
            int r0 = r0.size()
            F.K r1 = new F.K
            r1.<init>(r0)
            java.util.ArrayList r7 = r7.f85888a
            int r0 = r7.size()
            r2 = 0
        L1b:
            if (r2 >= r0) goto L3f
            java.lang.Object r3 = r7.get(r2)
            z0.e0 r3 = (p506z0.C6966e0) r3
            java.lang.Object r4 = r3.f86015b
            int r5 = r3.f86014a
            if (r4 == 0) goto L35
            z0.d0 r4 = new z0.d0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object r6 = r3.f86015b
            r4.<init>(r5, r6)
            goto L39
        L35:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
        L39:
            B0.b.a(r1, r4, r3)
            int r2 = r2 + 1
            goto L1b
        L3f:
            B0.b r7 = new B0.b
            r7.<init>(r1)
            return r7
        L45:
            java.lang.Object r7 = r7.f85693b
            yi.X r7 = (p503yi.X) r7
            java.lang.reflect.Member r0 = r7.v()
            r1 = 0
            java.lang.Object r7 = r7.w(r0, r1)
            return r7
    }
}

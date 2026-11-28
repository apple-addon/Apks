package p195j3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60086a;

    public /* synthetic */ l(int r1) {
            r0 = this;
            r0.f60086a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            int r0 = r0.f60086a
            switch(r0) {
                case 0: goto L16;
                default: goto L5;
            }
        L5:
            m1.u r1 = (p252m1.InterfaceC5472u) r1
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r0 = r2.intValue()
            int r0 = r1.x(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L16:
            j3.r r1 = (p195j3.r) r1
            j3.j r2 = (p195j3.AbstractC5090j) r2
            r1.getClass()
            java.lang.String r0 = r2.f60082a
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "KEY"
            r1.<init>(r2, r0)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r1}
            androidx.work.b$a r1 = new androidx.work.b$a
            r1.<init>()
            r2 = 0
            r0 = r0[r2]
            java.lang.Object r2 = r0.getFirst()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r0 = r0.getSecond()
            r1.a(r0, r2)
            androidx.work.b r0 = new androidx.work.b
            java.util.LinkedHashMap r1 = r1.f34064a
            r0.<init>(r1)
            androidx.work.b.C0407b.c(r0)
            return r0
    }
}

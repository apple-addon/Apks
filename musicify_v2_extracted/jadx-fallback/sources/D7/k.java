package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2707a;

    public /* synthetic */ k(int r1) {
            r0 = this;
            r0.f2707a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r1 = r1.f2707a
            switch(r1) {
                case 0: goto L1c;
                default: goto L5;
            }
        L5:
            L0.w r2 = (L0.w) r2
            z1.c r3 = (p507z1.C7015c) r3
            java.lang.String r1 = r3.f86347b
            L0.u r0 = p507z1.H.f86248b
            java.util.List<z1.c$d<? extends z1.c$a>> r3 = r3.f86346a
            java.lang.Object r2 = p507z1.H.a(r3, r0, r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.util.ArrayList r1 = p042bi.o.p(r1)
            return r1
        L1c:
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r1 = r2.intValue()
            java.util.List r3 = (java.util.List) r3
            java.lang.String r2 = "groupRowIds"
            kotlin.jvm.internal.l.g(r3, r2)
            D7.j$a r2 = new D7.j$a
            r2.<init>(r1, r3)
            return r2
    }
}

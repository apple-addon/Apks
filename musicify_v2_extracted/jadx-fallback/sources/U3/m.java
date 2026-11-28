package U3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements java.util.Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21930a;

    public /* synthetic */ m(int r1) {
            r0 = this;
            r0.f21930a = r1
            r0.<init>()
            return
    }

    @Override // java.util.Comparator
    public final int compare(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            int r0 = r0.f21930a
            switch(r0) {
                case 0: goto L12;
                default: goto L5;
            }
        L5:
            x4.b$a r1 = (x4.b.a) r1
            x4.b$a r2 = (x4.b.a) r2
            int r0 = r2.f82946b
            int r1 = r1.f82946b
            int r0 = java.lang.Integer.compare(r0, r1)
            return r0
        L12:
            java.util.List r1 = (java.util.List) r1
            java.util.List r2 = (java.util.List) r2
            r0 = 0
            java.lang.Object r1 = r1.get(r0)
            U3.n$f r1 = (U3.n.f) r1
            java.lang.Object r0 = r2.get(r0)
            U3.n$f r0 = (U3.n.f) r0
            int r0 = r1.g(r0)
            return r0
    }
}

package V3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements java.util.Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23442a;

    public /* synthetic */ m(int r1) {
            r0 = this;
            r0.f23442a = r1
            r0.<init>()
            return
    }

    @Override // java.util.Comparator
    public final int compare(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            int r0 = r0.f23442a
            switch(r0) {
                case 0: goto L16;
                default: goto L5;
            }
        L5:
            W.Y r1 = (W.Y) r1
            W.Y r2 = (W.Y) r2
            int r0 = r1.getIndex()
            int r1 = r2.getIndex()
            int r0 = kotlin.jvm.internal.l.h(r0, r1)
            return r0
        L16:
            V3.n$a r1 = (V3.n.a) r1
            V3.n$a r2 = (V3.n.a) r2
            float r0 = r1.f23453c
            float r1 = r2.f23453c
            int r0 = java.lang.Float.compare(r0, r1)
            return r0
    }
}

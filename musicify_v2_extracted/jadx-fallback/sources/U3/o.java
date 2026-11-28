package U3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements java.util.Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22039a;

    public /* synthetic */ o(int r1) {
            r0 = this;
            r0.f22039a = r1
            r0.<init>()
            return
    }

    @Override // java.util.Comparator
    public final int compare(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            int r0 = r0.f22039a
            switch(r0) {
                case 0: goto L12;
                default: goto L5;
            }
        L5:
            W.J0 r1 = (W.J0) r1
            W.J0 r2 = (W.J0) r2
            int r0 = r2.f24420a
            int r1 = r1.f24420a
            int r0 = kotlin.jvm.internal.l.h(r0, r1)
            return r0
        L12:
            U3.n$h r1 = (U3.n.h) r1
            U3.n$h r2 = (U3.n.h) r2
            int r0 = U3.n.h.g(r1, r2)
            return r0
    }
}

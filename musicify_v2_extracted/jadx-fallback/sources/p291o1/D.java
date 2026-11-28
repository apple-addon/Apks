package p291o1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements java.util.Comparator {
    @Override // java.util.Comparator
    public final int compare(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            o1.E r3 = (p291o1.E) r3
            o1.E r4 = (p291o1.E) r4
            o1.J r2 = r3.f66496j0
            o1.T r2 = r2.f66543p
            float r2 = r2.f66642h0
            o1.J r0 = r4.f66496j0
            o1.T r0 = r0.f66543p
            float r0 = r0.f66642h0
            int r1 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r1 != 0) goto L21
            int r2 = r3.I()
            int r3 = r4.I()
            int r2 = kotlin.jvm.internal.l.h(r2, r3)
            return r2
        L21:
            int r2 = java.lang.Float.compare(r2, r0)
            return r2
    }
}

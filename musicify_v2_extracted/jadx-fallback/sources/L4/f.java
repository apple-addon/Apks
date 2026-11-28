package L4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements java.util.Comparator {
    @Override // java.util.Comparator
    public final int compare(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            B3.a r1 = (B3.a) r1
            B3.a r2 = (B3.a) r2
            float r0 = r1.f838e
            float r0 = java.lang.Math.abs(r0)
            float r1 = r2.f838e
            float r1 = java.lang.Math.abs(r1)
            int r0 = java.lang.Float.compare(r0, r1)
            int r0 = r0 * (-1)
            return r0
    }
}

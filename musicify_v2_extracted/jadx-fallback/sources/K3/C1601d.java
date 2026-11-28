package K3;

/* JADX INFO: renamed from: K3.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1601d implements java.util.Comparator {
    @Override // java.util.Comparator
    public final int compare(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r0 = r2.intValue()
            int r0 = java.lang.Integer.bitCount(r0)
            int r1 = r1.intValue()
            int r1 = java.lang.Integer.bitCount(r1)
            int r0 = r0 - r1
            return r0
    }
}

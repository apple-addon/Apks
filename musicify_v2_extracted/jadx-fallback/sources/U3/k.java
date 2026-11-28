package U3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements java.util.Comparator {
    @Override // java.util.Comparator
    public final int compare(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.util.List r1 = (java.util.List) r1
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r0 = java.util.Collections.max(r1)
            U3.n$a r0 = (U3.n.a) r0
            java.lang.Object r1 = java.util.Collections.max(r2)
            U3.n$a r1 = (U3.n.a) r1
            int r0 = r0.g(r1)
            return r0
    }
}

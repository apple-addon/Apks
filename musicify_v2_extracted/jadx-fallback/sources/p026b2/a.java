package p026b2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements java.util.Comparator {
    @Override // java.util.Comparator
    public final int compare(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r1 = ":"
            java.lang.String[] r2 = r2.split(r1)
            r0 = 0
            r2 = r2[r0]
            int r2 = java.lang.Integer.parseInt(r2)
            java.lang.String[] r1 = r3.split(r1)
            r1 = r1[r0]
            int r1 = java.lang.Integer.parseInt(r1)
            int r2 = r2 - r1
            return r2
    }
}

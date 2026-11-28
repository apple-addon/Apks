package p443vg;

/* JADX INFO: renamed from: vg.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C6355j implements java.util.Comparator {
    @Override // java.util.Comparator
    public final int compare(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            java.io.File r3 = (java.io.File) r3
            java.io.File r4 = (java.io.File) r4
            long r0 = r4.lastModified()
            long r2 = r3.lastModified()
            int r2 = java.lang.Long.compare(r0, r2)
            return r2
    }
}

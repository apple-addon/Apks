package Bg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements java.util.Comparator {
    @Override // java.util.Comparator
    public final int compare(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.io.File r1 = (java.io.File) r1
            java.io.File r2 = (java.io.File) r2
            java.lang.String r0 = r2.getName()
            java.lang.String r1 = r1.getName()
            int r0 = r0.compareTo(r1)
            return r0
    }
}

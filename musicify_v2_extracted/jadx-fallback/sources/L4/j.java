package L4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements java.util.Comparator {
    @Override // java.util.Comparator
    public final int compare(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            androidx.media3.ui.b$b r2 = (androidx.media3.ui.b.C0378b) r2
            androidx.media3.ui.b$b r3 = (androidx.media3.ui.b.C0378b) r3
            int r1 = r3.f32111a
            int r0 = r2.f32111a
            int r1 = java.lang.Integer.compare(r1, r0)
            if (r1 == 0) goto Lf
            return r1
        Lf:
            java.lang.String r1 = r3.f32113c
            java.lang.String r0 = r2.f32113c
            int r1 = r1.compareTo(r0)
            if (r1 == 0) goto L1a
            return r1
        L1a:
            java.lang.String r1 = r3.f32114d
            java.lang.String r2 = r2.f32114d
            int r1 = r1.compareTo(r2)
            return r1
    }
}

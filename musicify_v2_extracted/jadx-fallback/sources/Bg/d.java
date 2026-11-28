package Bg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements java.util.Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1423a;

    public /* synthetic */ d(int r1) {
            r0 = this;
            r0.f1423a = r1
            r0.<init>()
            return
    }

    @Override // java.util.Comparator
    public final int compare(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r1 = r1.f1423a
            switch(r1) {
                case 0: goto L28;
                default: goto L5;
            }
        L5:
            androidx.media3.ui.b$b r2 = (androidx.media3.ui.b.C0378b) r2
            androidx.media3.ui.b$b r3 = (androidx.media3.ui.b.C0378b) r3
            int r1 = r3.f32112b
            int r0 = r2.f32112b
            int r1 = java.lang.Integer.compare(r1, r0)
            if (r1 == 0) goto L14
            goto L27
        L14:
            java.lang.String r1 = r2.f32113c
            java.lang.String r0 = r3.f32113c
            int r1 = r1.compareTo(r0)
            if (r1 == 0) goto L1f
            goto L27
        L1f:
            java.lang.String r1 = r2.f32114d
            java.lang.String r2 = r3.f32114d
            int r1 = r1.compareTo(r2)
        L27:
            return r1
        L28:
            java.io.File r2 = (java.io.File) r2
            java.io.File r3 = (java.io.File) r3
            java.lang.String r1 = r2.getName()
            int r2 = Bg.e.f1425f
            r0 = 0
            java.lang.String r1 = r1.substring(r0, r2)
            java.lang.String r3 = r3.getName()
            java.lang.String r2 = r3.substring(r0, r2)
            int r1 = r1.compareTo(r2)
            return r1
    }
}

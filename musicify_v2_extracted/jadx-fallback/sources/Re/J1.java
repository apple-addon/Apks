package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class J1 implements java.util.Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17440a;

    public /* synthetic */ J1(int r1) {
            r0 = this;
            r0.f17440a = r1
            r0.<init>()
            return
    }

    @Override // java.util.Comparator
    public final int compare(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r2 = r2.f17440a
            switch(r2) {
                case 0: goto L12;
                default: goto L5;
            }
        L5:
            wc.a r3 = (p458wc.a) r3
            java.lang.String r2 = r3.f82298a
            wc.a r4 = (p458wc.a) r4
            java.lang.String r3 = r4.f82298a
            int r2 = com.apple.android.music.library3.librarypin.o.g(r2, r3)
            return r2
        L12:
            java.lang.Long r3 = (java.lang.Long) r3
            java.lang.Long r4 = (java.lang.Long) r4
            long r2 = r3.longValue()
            long r0 = r4.longValue()
            int r2 = java.lang.Long.compare(r2, r0)
            return r2
    }
}

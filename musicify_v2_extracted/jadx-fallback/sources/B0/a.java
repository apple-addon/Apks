package B0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements java.util.Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f753b;

    public /* synthetic */ a(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f752a = r2
            r0.f753b = r1
            r0.<init>()
            return
    }

    @Override // java.util.Comparator
    public final int compare(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f752a
            switch(r0) {
                case 0: goto L2a;
                default: goto L5;
            }
        L5:
            W.Y r2 = (W.Y) r2
            java.lang.Object r2 = r2.getKey()
            java.lang.Object r1 = r1.f753b
            W.N r1 = (W.N) r1
            int r2 = r1.b(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            W.Y r3 = (W.Y) r3
            java.lang.Object r3 = r3.getKey()
            int r1 = r1.b(r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r1 = com.apple.android.music.library3.librarypin.o.g(r2, r1)
            return r1
        L2a:
            java.lang.Object r1 = r1.f753b
            Ba.f0 r1 = (Ba.f0) r1
            java.lang.Object r2 = r1.invoke(r2)
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            java.lang.Object r1 = r1.invoke(r3)
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            int r1 = com.apple.android.music.library3.librarypin.o.g(r2, r1)
            return r1
    }
}

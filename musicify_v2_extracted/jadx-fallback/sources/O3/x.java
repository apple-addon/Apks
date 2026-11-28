package O3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements java.util.Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O3.y.d f14584a;

    public /* synthetic */ x(O3.y.d r1) {
            r0 = this;
            r0.<init>()
            r0.f14584a = r1
            return
    }

    @Override // java.util.Comparator
    public final int compare(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            O3.y$d r0 = r0.f14584a
            int r2 = r0.getScore(r2)
            int r0 = r0.getScore(r1)
            int r2 = r2 - r0
            return r2
    }
}

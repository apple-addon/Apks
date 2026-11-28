package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D<T> implements java.util.Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W.N f24368a;

    public D(W.N r1) {
            r0 = this;
            r0.<init>()
            r0.f24368a = r1
            return
    }

    @Override // java.util.Comparator
    public final int compare(T r1, T r2) {
            r0 = this;
            W.Y r2 = (W.Y) r2
            java.lang.Object r2 = r2.getKey()
            W.N r0 = r0.f24368a
            int r2 = r0.b(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            W.Y r1 = (W.Y) r1
            java.lang.Object r1 = r1.getKey()
            int r0 = r0.b(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = com.apple.android.music.library3.librarypin.o.g(r2, r0)
            return r0
    }
}

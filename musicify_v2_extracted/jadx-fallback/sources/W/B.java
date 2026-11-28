package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B<T> implements java.util.Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W.N f24364a;

    public B(W.N r1) {
            r0 = this;
            r0.<init>()
            r0.f24364a = r1
            return
    }

    @Override // java.util.Comparator
    public final int compare(T r1, T r2) {
            r0 = this;
            W.Y r1 = (W.Y) r1
            java.lang.Object r1 = r1.getKey()
            W.N r0 = r0.f24364a
            int r1 = r0.b(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            W.Y r2 = (W.Y) r2
            java.lang.Object r2 = r2.getKey()
            int r0 = r0.b(r2)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = com.apple.android.music.library3.librarypin.o.g(r1, r0)
            return r0
    }
}

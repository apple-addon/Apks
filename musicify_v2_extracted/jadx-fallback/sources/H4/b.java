package H4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Tf.e, Dh.e {
    public static int a(int r0, int r1, int r2, int r3) {
            int r0 = r0 * r1
            int r0 = r0 + r2
            int r0 = r0 * r3
            return r0
    }

    public static Q.l b(p506z0.InterfaceC6988n r1) {
            Q.l r0 = new Q.l
            r0.<init>()
            r1.t(r0)
            return r0
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            com.apple.android.medialibrary.results.SVMediaError r1 = (com.apple.android.medialibrary.results.SVMediaError) r1
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            kotlin.jvm.internal.l.d(r1)
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r1.code()
            java.util.Objects.toString(r0)
            return
    }

    @Override // Tf.e
    public java.lang.Object apply(java.lang.Object r1) {
            r0 = this;
            Z3.n r1 = (Z3.InterfaceC2806n) r1
            Z3.n r0 = r1.d()
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            return r0
    }
}

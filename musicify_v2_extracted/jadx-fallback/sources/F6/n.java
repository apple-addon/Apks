package F6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class n<T> extends D6.a<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.concurrent.ExecutorService f3939e = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G6.g f3940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ah.b f3941d;

    static {
            r0 = 13
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newFixedThreadPool(r0)
            F6.n.f3939e = r0
            return
    }

    public n(int r1, java.lang.String r2, G6.g r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.f3940c = r3
            r1 = 0
            r0.f3941d = r1
            return
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> r4) {
            r3 = this;
            G6.g r0 = r3.f3940c
            boolean r1 = r0.l()
            if (r1 == 0) goto Lc
            r3.t(r4)
            return
        Lc:
            r3.p()
            Ah.b r3 = r3.f3941d
            if (r3 == 0) goto L33
            boolean r3 = r3.e()
            if (r3 != 0) goto L33
            A6.b r3 = new A6.b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "ERROR Not Ready to Read state: "
            r1.<init>(r2)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.state()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r3.<init>(r0)
            r4.onError(r3)
        L33:
            return
    }

    @Override // D6.a
    public final boolean o() {
            r0 = this;
            G6.g r0 = r0.f3940c
            boolean r0 = r0.l()
            return r0
    }

    @Override // D6.a
    public final Ah.b q() {
            r0 = this;
            Ah.b r0 = r0.f3941d
            return r0
    }

    @Override // D6.a
    public final void s(Ah.b r1) {
            r0 = this;
            r0.f3941d = r1
            return
    }

    public abstract void t(p522zh.o<? super T> r1);
}

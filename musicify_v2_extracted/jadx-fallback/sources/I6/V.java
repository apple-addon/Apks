package I6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class V<T> extends D6.a<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.concurrent.ExecutorService f7270e = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G6.g f7271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ah.b f7272d;

    static {
            r0 = 1
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newFixedThreadPool(r0)
            I6.V.f7270e = r0
            return
    }

    public V(int r1, java.lang.String r2, G6.g r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.f7271c = r3
            r1 = 0
            r0.f7272d = r1
            java.lang.System.currentTimeMillis()
            java.util.concurrent.ExecutorService r0 = I6.V.f7270e
            java.util.concurrent.ThreadPoolExecutor r0 = (java.util.concurrent.ThreadPoolExecutor) r0
            r0.getActiveCount()
            r0.getTaskCount()
            r0.getCompletedTaskCount()
            java.util.concurrent.BlockingQueue r0 = r0.getQueue()
            java.util.stream.Stream r0 = r0.stream()
            I6.U r1 = new I6.U
            r1.<init>()
            java.util.stream.Stream r0 = r0.filter(r1)
            r0.count()
            return
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> r4) {
            r3 = this;
            boolean r0 = r3.t()
            if (r0 == 0) goto La
            r3.u(r4)
            return
        La:
            r3.p()
            Ah.b r0 = r3.f7272d
            if (r0 == 0) goto L33
            boolean r0 = r0.e()
            if (r0 != 0) goto L33
            A6.b r0 = new A6.b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "ERROR Not Ready to Write state: "
            r1.<init>(r2)
            G6.g r3 = r3.f7271c
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = r3.state()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            r4.onError(r0)
        L33:
            return
    }

    @Override // D6.a
    public final boolean o() {
            r0 = this;
            java.lang.System.currentTimeMillis()
            G6.g r0 = r0.f7271c
            boolean r0 = r0.J()
            return r0
    }

    @Override // D6.a
    public final Ah.b q() {
            r0 = this;
            Ah.b r0 = r0.f7272d
            return r0
    }

    @Override // D6.a
    public final void s(Ah.b r1) {
            r0 = this;
            r0.f7272d = r1
            return
    }

    public boolean t() {
            r0 = this;
            java.lang.System.currentTimeMillis()
            G6.g r0 = r0.f7271c
            boolean r0 = r0.J()
            return r0
    }

    public abstract void u(p522zh.o<? super T> r1);
}

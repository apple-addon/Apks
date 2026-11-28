package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements Jd.b<java.util.concurrent.Executor> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Hd.q f6288a = null;

        static {
                Hd.q r0 = new Hd.q
                r0.<init>()
                Hd.q.a.f6288a = r0
                return
        }
    }

    @Override // Zh.a
    public final java.lang.Object get() {
            r1 = this;
            Hd.s r1 = new Hd.s
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor()
            r1.<init>(r0)
            return r1
    }
}

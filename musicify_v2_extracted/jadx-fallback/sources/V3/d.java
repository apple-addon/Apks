package V3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface d {

    /* JADX INFO: compiled from: MusicApp */
    public interface a {

        /* JADX INFO: renamed from: V3.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0241a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.util.concurrent.CopyOnWriteArrayList<V3.d.a.C0241a.C0242a> f23376a;

            /* JADX INFO: renamed from: V3.d$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0242a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final android.os.Handler f23377a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final V3.d.a f23378b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public boolean f23379c;

                public C0242a(android.os.Handler r1, V3.d.a r2) {
                        r0 = this;
                        r0.<init>()
                        r0.f23377a = r1
                        r0.f23378b = r2
                        return
                }
            }

            public C0241a() {
                    r1 = this;
                    r1.<init>()
                    java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
                    r0.<init>()
                    r1.f23376a = r0
                    return
            }
        }

        void onBandwidthSample(int r1, long r2, long r4);
    }

    void a(android.os.Handler r1, V3.d.a r2);

    void b(V3.d.a r1);

    long getBitrateEstimate();

    V3.g getTransferListener();
}

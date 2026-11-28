package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.datastore.preferences.protobuf.J.a<K, V> f30615a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.datastore.preferences.protobuf.q0 f30616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.datastore.preferences.protobuf.q0 f30617b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final N2.g f30618c;

        public a(androidx.datastore.preferences.protobuf.q0 r1, androidx.datastore.preferences.protobuf.q0 r2, N2.g r3) {
                r0 = this;
                r0.<init>()
                r0.f30616a = r1
                r0.f30617b = r2
                r0.f30618c = r3
                return
        }
    }

    public J(androidx.datastore.preferences.protobuf.q0 r2, androidx.datastore.preferences.protobuf.q0 r3, N2.g r4) {
            r1 = this;
            r1.<init>()
            androidx.datastore.preferences.protobuf.J$a r0 = new androidx.datastore.preferences.protobuf.J$a
            r0.<init>(r2, r3, r4)
            r1.f30615a = r0
            return
    }

    public static <K, V> int a(androidx.datastore.preferences.protobuf.J.a<K, V> r2, K r3, V r4) {
            androidx.datastore.preferences.protobuf.q0 r0 = r2.f30616a
            r1 = 1
            int r3 = androidx.datastore.preferences.protobuf.C2845s.b(r0, r1, r3)
            androidx.datastore.preferences.protobuf.q0 r2 = r2.f30617b
            r0 = 2
            int r2 = androidx.datastore.preferences.protobuf.C2845s.b(r2, r0, r4)
            int r2 = r2 + r3
            return r2
    }

    public static <K, V> void b(androidx.datastore.preferences.protobuf.AbstractC2838k r2, androidx.datastore.preferences.protobuf.J.a<K, V> r3, K r4, V r5) throws java.io.IOException {
            androidx.datastore.preferences.protobuf.q0 r0 = r3.f30616a
            r1 = 1
            androidx.datastore.preferences.protobuf.C2845s.k(r2, r0, r1, r4)
            androidx.datastore.preferences.protobuf.q0 r3 = r3.f30617b
            r4 = 2
            androidx.datastore.preferences.protobuf.C2845s.k(r2, r3, r4, r5)
            return
    }
}

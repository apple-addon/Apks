package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2851y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.nio.charset.Charset f30768a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f30769b = null;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        int getNumber();
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        boolean a();
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c<E> extends java.util.List<E>, java.util.RandomAccess {
        void i();

        boolean j();

        androidx.datastore.preferences.protobuf.C2851y.c<E> k(int r1);
    }

    static {
            java.lang.String r0 = "US-ASCII"
            java.nio.charset.Charset.forName(r0)
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            androidx.datastore.preferences.protobuf.C2851y.f30768a = r0
            java.lang.String r0 = "ISO-8859-1"
            java.nio.charset.Charset.forName(r0)
            r0 = 0
            byte[] r1 = new byte[r0]
            androidx.datastore.preferences.protobuf.C2851y.f30769b = r1
            java.nio.ByteBuffer.wrap(r1)
            androidx.datastore.preferences.protobuf.i$a r2 = new androidx.datastore.preferences.protobuf.i$a
            r2.<init>(r1, r0, r0, r0)
            r2.e(r0)     // Catch: androidx.datastore.preferences.protobuf.C2852z -> L23
            return
        L23:
            r0 = move-exception
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r0)
            throw r1
    }

    public static void a(java.lang.Object r0, java.lang.String r1) {
            if (r0 == 0) goto L3
            return
        L3:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r1)
            throw r0
    }

    public static int b(long r2) {
            r0 = 32
            long r0 = r2 >>> r0
            long r2 = r2 ^ r0
            int r2 = (int) r2
            return r2
    }
}

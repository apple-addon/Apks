package K3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f10286d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f10287e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.nio.ByteBuffer f10288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10290c;

    static {
            r0 = 47
            byte[] r0 = new byte[r0]
            r0 = {x0014: FILL_ARRAY_DATA , data: [79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, -128, -69, 0, 0, 0, 0, 0} // fill-array
            K3.S.f10286d = r0
            r0 = 44
            byte[] r0 = new byte[r0]
            r0 = {x0030: FILL_ARRAY_DATA , data: [79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0} // fill-array
            K3.S.f10287e = r0
            return
    }

    public static void a(int r1, long r2, java.nio.ByteBuffer r4, int r5, boolean r6) {
            r0 = 79
            r4.put(r0)
            r0 = 103(0x67, float:1.44E-43)
            r4.put(r0)
            r4.put(r0)
            r0 = 83
            r4.put(r0)
            r0 = 0
            r4.put(r0)
            if (r6 == 0) goto L1a
            r6 = 2
            goto L1b
        L1a:
            r6 = r0
        L1b:
            r4.put(r6)
            r4.putLong(r2)
            r4.putInt(r0)
            r4.putInt(r1)
            r4.putInt(r0)
            long r1 = (long) r5
            byte r1 = W.K.c(r1)
            r4.put(r1)
            return
    }
}

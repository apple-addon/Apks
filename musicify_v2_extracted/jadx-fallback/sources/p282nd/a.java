package p282nd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f65856c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f65857d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[][] f65858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char[][] f65859b;

    static {
            r0 = 8000(0x1f40, float:1.121E-41)
            r1 = 2000(0x7d0, float:2.803E-42)
            int[] r0 = new int[]{r0, r0, r1, r1}
            p282nd.a.f65856c = r0
            r0 = 4000(0xfa0, float:5.605E-42)
            r1 = 200(0xc8, float:2.8E-43)
            int[] r0 = new int[]{r0, r0, r1, r1}
            p282nd.a.f65857d = r0
            return
    }

    public a() {
            r2 = this;
            r2.<init>()
            r0 = 4
            byte[][] r1 = new byte[r0][]
            r2.f65858a = r1
            char[][] r0 = new char[r0][]
            r2.f65859b = r0
            return
    }

    public final byte[] a(int r4) {
            r3 = this;
            int[] r0 = p282nd.a.f65856c
            r0 = r0[r4]
            if (r0 <= 0) goto L7
            goto L8
        L7:
            r0 = 0
        L8:
            byte[][] r3 = r3.f65858a
            r1 = r3[r4]
            if (r1 == 0) goto L16
            int r2 = r1.length
            if (r2 >= r0) goto L12
            goto L16
        L12:
            r0 = 0
            r3[r4] = r0
            return r1
        L16:
            byte[] r3 = new byte[r0]
            return r3
    }
}

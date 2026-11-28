package p205jd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final char[] f61097d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f61098e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p282nd.h f61099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p282nd.c f61100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final char[] f61101c;

    static {
            char[] r0 = p205jd.a.f61092a
            java.lang.Object r0 = r0.clone()
            char[] r0 = (char[]) r0
            p205jd.b.f61097d = r0
            byte[] r0 = p205jd.a.f61093b
            java.lang.Object r0 = r0.clone()
            byte[] r0 = (byte[]) r0
            p205jd.b.f61098e = r0
            return
    }

    public b() {
            r2 = this;
            r2.<init>()
            r0 = 6
            char[] r0 = new char[r0]
            r2.f61101c = r0
            r2 = 0
            r1 = 92
            r0[r2] = r1
            r2 = 2
            r1 = 48
            r0[r2] = r1
            r2 = 3
            r0[r2] = r1
            return
    }

    public static int a(int r3, int r4) {
            r0 = 56320(0xdc00, float:7.8921E-41)
            if (r4 < r0) goto L16
            r1 = 57343(0xdfff, float:8.0355E-41)
            if (r4 > r1) goto L16
            r1 = 55296(0xd800, float:7.7486E-41)
            int r3 = r3 - r1
            int r3 = r3 << 10
            r1 = 65536(0x10000, float:9.1835E-41)
            int r3 = r3 + r1
            int r4 = r4 - r0
            int r4 = r4 + r3
            return r4
        L16:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Broken surrogate pair: first char 0x"
            r1.<init>(r2)
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r1.append(r3)
            java.lang.String r3 = ", second 0x"
            r1.append(r3)
            java.lang.String r3 = java.lang.Integer.toHexString(r4)
            r1.append(r3)
            java.lang.String r3 = "; illegal combination"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static void b(int r1) {
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = p205jd.f.c(r1)
            r0.<init>(r1)
            throw r0
    }
}

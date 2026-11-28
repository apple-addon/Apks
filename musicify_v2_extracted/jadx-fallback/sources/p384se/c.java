package p384se;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f75680a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f75681b = null;

    static {
            r0 = 16
            char[] r1 = new char[r0]
            r1 = {x0012: FILL_ARRAY_DATA , data: [48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70} // fill-array
            p384se.c.f75680a = r1
            char[] r0 = new char[r0]
            r0 = {x0026: FILL_ARRAY_DATA , data: [48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102} // fill-array
            p384se.c.f75681b = r0
            return
    }

    public static java.lang.String a(byte[] r7) {
            int r0 = r7.length
            int r0 = r0 + r0
            char[] r0 = new char[r0]
            r1 = 0
            r2 = r1
        L6:
            int r3 = r7.length
            if (r1 >= r3) goto L22
            r3 = r7[r1]
            r4 = r3 & 255(0xff, float:3.57E-43)
            int r5 = r2 + 1
            char[] r6 = p384se.c.f75681b
            int r4 = r4 >>> 4
            char r4 = r6[r4]
            r0[r2] = r4
            r3 = r3 & 15
            char r3 = r6[r3]
            r0[r5] = r3
            int r2 = r2 + 2
            int r1 = r1 + 1
            goto L6
        L22:
            java.lang.String r7 = new java.lang.String
            r7.<init>(r0)
            return r7
    }
}

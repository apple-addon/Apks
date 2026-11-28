package p347qi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public a() {
            r0 = this;
            r0.<init>()
            return
    }

    public static int a(double r2) {
            boolean r0 = java.lang.Double.isNaN(r2)
            if (r0 != 0) goto L22
            r0 = 4746794007244308480(0x41dfffffffc00000, double:2.147483647E9)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L13
            r2 = 2147483647(0x7fffffff, float:NaN)
            return r2
        L13:
            r0 = -4476578029606273024(0xc1e0000000000000, double:-2.147483648E9)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L1c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            return r2
        L1c:
            long r2 = java.lang.Math.round(r2)
            int r2 = (int) r2
            return r2
        L22:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Cannot round NaN value."
            r2.<init>(r3)
            throw r2
    }

    public static int b(float r1) {
            boolean r0 = java.lang.Float.isNaN(r1)
            if (r0 != 0) goto Lb
            int r1 = java.lang.Math.round(r1)
            return r1
        Lb:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Cannot round NaN value."
            r1.<init>(r0)
            throw r1
    }

    public static long c(double r1) {
            boolean r0 = java.lang.Double.isNaN(r1)
            if (r0 != 0) goto Lb
            long r1 = java.lang.Math.round(r1)
            return r1
        Lb:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Cannot round NaN value."
            r1.<init>(r2)
            throw r1
    }
}

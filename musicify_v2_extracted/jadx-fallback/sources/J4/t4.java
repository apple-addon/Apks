package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String f9012d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.String f9013e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.lang.String f9014f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f9016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.os.Bundle f9017c;

    static {
            int r0 = C3.d0.f1720a
            r0 = 0
            r1 = 36
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.t4.f9012d = r0
            r0 = 1
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.t4.f9013e = r0
            r0 = 2
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.t4.f9014f = r0
            return
    }

    public t4(int r3) {
            r2 = this;
            java.lang.String r0 = "no error message provided"
            android.os.Bundle r1 = android.os.Bundle.EMPTY
            r2.<init>(r0, r3, r1)
            return
    }

    public t4(java.lang.String r2, int r3, android.os.Bundle r4) {
            r1 = this;
            r1.<init>()
            r0 = 1
            if (r3 < 0) goto La
            if (r3 != r0) goto L9
            goto La
        L9:
            r0 = 0
        La:
            F3.m.n(r0)
            r1.f9015a = r3
            r1.f9016b = r2
            r1.f9017c = r4
            return
    }

    public static J4.t4 a(android.os.Bundle r3) {
            java.lang.String r0 = J4.t4.f9012d
            r1 = 1000(0x3e8, float:1.401E-42)
            int r0 = r3.getInt(r0, r1)
            java.lang.String r1 = J4.t4.f9013e
            java.lang.String r2 = ""
            java.lang.String r1 = r3.getString(r1, r2)
            java.lang.String r2 = J4.t4.f9014f
            android.os.Bundle r3 = r3.getBundle(r2)
            android.os.Bundle r3 = C3.d0.n(r3)
            J4.t4 r2 = new J4.t4
            if (r3 != 0) goto L20
            android.os.Bundle r3 = android.os.Bundle.EMPTY
        L20:
            r2.<init>(r1, r0, r3)
            return r2
    }

    public final android.os.Bundle b() {
            r3 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = J4.t4.f9012d
            int r2 = r3.f9015a
            r0.putInt(r1, r2)
            java.lang.String r1 = J4.t4.f9013e
            java.lang.String r2 = r3.f9016b
            r0.putString(r1, r2)
            android.os.Bundle r3 = r3.f9017c
            boolean r1 = r3.isEmpty()
            if (r1 != 0) goto L20
            java.lang.String r1 = J4.t4.f9014f
            r0.putBundle(r1, r3)
        L20:
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof J4.t4
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            J4.t4 r5 = (J4.t4) r5
            int r1 = r5.f9015a
            int r3 = r4.f9015a
            if (r3 != r1) goto L1d
            java.lang.String r4 = r4.f9016b
            java.lang.String r5 = r5.f9016b
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L1d
            return r0
        L1d:
            return r2
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f9015a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = r1.f9016b
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }
}

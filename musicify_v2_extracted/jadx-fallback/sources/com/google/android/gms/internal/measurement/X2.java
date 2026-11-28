package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class X2 implements java.io.Serializable, java.lang.Iterable<java.lang.Byte> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.C4577c3 f53652b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p221k8.V f53653c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53654a;

    static {
            com.google.android.gms.internal.measurement.c3 r0 = new com.google.android.gms.internal.measurement.c3
            byte[] r1 = com.google.android.gms.internal.measurement.C4709v3.f53902b
            r0.<init>(r1)
            com.google.android.gms.internal.measurement.X2.f53652b = r0
            k8.V r0 = new k8.V
            r1 = 8
            r0.<init>(r1)
            com.google.android.gms.internal.measurement.X2.f53653c = r0
            return
    }

    public X2() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f53654a = r0
            return
    }

    public static int e(int r3, int r4, int r5) {
            int r0 = r4 - r3
            r1 = r3 | r4
            r1 = r1 | r0
            int r2 = r5 - r4
            r1 = r1 | r2
            if (r1 >= 0) goto L38
            if (r3 < 0) goto L2a
            if (r4 >= r3) goto L1c
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "Beginning index larger than ending index: "
            java.lang.String r1 = ", "
            java.lang.String r3 = J3.r.d(r3, r4, r0, r1)
            r5.<init>(r3)
            throw r5
        L1c:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "End index: "
            java.lang.String r1 = " >= "
            java.lang.String r4 = J3.r.d(r4, r5, r0, r1)
            r3.<init>(r4)
            throw r3
        L2a:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.String r5 = "Beginning index: "
            java.lang.String r0 = " < 0"
            java.lang.String r3 = J3.C1358q.d(r3, r5, r0)
            r4.<init>(r3)
            throw r4
        L38:
            return r0
    }

    public static com.google.android.gms.internal.measurement.C4577c3 g(byte[] r3, int r4, int r5) {
            int r0 = r4 + r5
            int r1 = r3.length
            e(r4, r0, r1)
            com.google.android.gms.internal.measurement.c3 r0 = new com.google.android.gms.internal.measurement.c3
            k8.V r1 = com.google.android.gms.internal.measurement.X2.f53653c
            r1.getClass()
            byte[] r1 = new byte[r5]
            r2 = 0
            java.lang.System.arraycopy(r3, r4, r1, r2, r5)
            r0.<init>(r1)
            return r0
    }

    public abstract byte d(int r1);

    public abstract boolean equals(java.lang.Object r1);

    public abstract com.google.android.gms.internal.measurement.C4577c3 f();

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f53654a
            if (r0 != 0) goto L11
            int r0 = r1.r()
            int r0 = r1.s(r0, r0)
            if (r0 != 0) goto Lf
            r0 = 1
        Lf:
            r1.f53654a = r0
        L11:
            return r0
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ java.util.Iterator<java.lang.Byte> iterator() {
            r1 = this;
            com.google.android.gms.internal.measurement.Z2 r0 = new com.google.android.gms.internal.measurement.Z2
            r0.<init>(r1)
            return r0
    }

    public abstract void n(com.google.android.gms.internal.measurement.AbstractC4591e3.a r1) throws java.io.IOException;

    public abstract byte q(int r1);

    public abstract int r();

    public abstract int s(int r1, int r2);

    public final java.lang.String toString() {
            r5 = this;
            java.util.Locale r0 = java.util.Locale.ROOT
            int r0 = java.lang.System.identityHashCode(r5)
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            int r1 = r5.r()
            int r2 = r5.r()
            r3 = 50
            if (r2 > r3) goto L1b
            java.lang.String r5 = p242la.C5335f0.J(r5)
            goto L29
        L1b:
            com.google.android.gms.internal.measurement.c3 r5 = r5.f()
            java.lang.String r5 = p242la.C5335f0.J(r5)
            java.lang.String r2 = "..."
            java.lang.String r5 = A.c.d(r5, r2)
        L29:
            java.lang.String r2 = "<ByteString@"
            java.lang.String r3 = " size="
            java.lang.String r4 = " contents=\""
            java.lang.StringBuilder r0 = J3.G.c(r2, r1, r0, r3, r4)
            java.lang.String r1 = "\">"
            java.lang.String r5 = J3.B.a(r0, r5, r1)
            return r5
    }
}

package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.s6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4502s6 implements java.lang.Iterable, java.io.Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.cast.C4494r6 f53286b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53287a;

    static {
            com.google.android.gms.internal.cast.r6 r0 = new com.google.android.gms.internal.cast.r6
            byte[] r1 = com.google.android.gms.internal.cast.Q6.f52974b
            r0.<init>(r1)
            com.google.android.gms.internal.cast.AbstractC4502s6.f53286b = r0
            int r0 = com.google.android.gms.internal.cast.C4455m6.f53209a
            return
    }

    public AbstractC4502s6() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f53287a = r0
            return
    }

    public static void r(int r4) {
            int r0 = r4 + (-47)
            r1 = 47
            r0 = r0 | r1
            if (r0 < 0) goto L8
            return
        L8:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = java.lang.String.valueOf(r1)
            int r1 = r1.length()
            java.lang.String r2 = java.lang.String.valueOf(r4)
            int r1 = r1 + 15
            int r2 = r2.length()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r1 = r1 + r2
            r3.<init>(r1)
            java.lang.String r1 = "End index: 47 >= "
            java.lang.String r4 = C3.c0.a(r4, r1, r3)
            r0.<init>(r4)
            throw r0
    }

    public abstract byte d(int r1);

    public abstract byte e(int r1);

    public abstract boolean equals(java.lang.Object r1);

    public abstract int f();

    public abstract com.google.android.gms.internal.cast.C4494r6 g();

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f53287a
            if (r0 != 0) goto L11
            int r0 = r1.f()
            int r0 = r1.q(r0, r0)
            if (r0 != 0) goto Lf
            r0 = 1
        Lf:
            r1.f53287a = r0
        L11:
            return r0
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ java.util.Iterator iterator() {
            r1 = this;
            com.google.android.gms.internal.cast.o6 r0 = new com.google.android.gms.internal.cast.o6
            r0.<init>(r1)
            return r0
    }

    public abstract void n(com.google.android.gms.internal.cast.C4510t6 r1) throws java.io.IOException;

    public abstract int q(int r1, int r2);

    public final java.lang.String toString() {
            r5 = this;
            java.util.Locale r0 = java.util.Locale.ROOT
            int r0 = java.lang.System.identityHashCode(r5)
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            int r1 = r5.f()
            int r2 = r5.f()
            r3 = 50
            if (r2 > r3) goto L1b
            java.lang.String r5 = com.google.android.gms.internal.cast.C4553z1.a(r5)
            goto L29
        L1b:
            com.google.android.gms.internal.cast.r6 r5 = r5.g()
            java.lang.String r5 = com.google.android.gms.internal.cast.C4553z1.a(r5)
            java.lang.String r2 = "..."
            java.lang.String r5 = r5.concat(r2)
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

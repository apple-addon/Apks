package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4376d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.internal.cast.C4376d f53095e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f53096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object[] f53097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f53098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f53099d;

    static {
            com.google.android.gms.internal.cast.d r0 = new com.google.android.gms.internal.cast.d
            r1 = 0
            int[] r2 = new int[r1]
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r0.<init>(r2, r3, r1)
            com.google.android.gms.internal.cast.C4376d.f53095e = r0
            return
    }

    public C4376d() {
            r3 = this;
            r0 = 8
            int[] r1 = new int[r0]
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2 = 1
            r3.<init>(r1, r0, r2)
            return
    }

    public C4376d(int[] r2, java.lang.Object[] r3, boolean r4) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f53098c = r0
            r1.f53096a = r2
            r1.f53097b = r3
            r1.f53099d = r4
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 1
            if (r2 != r3) goto L4
            return r0
        L4:
            r2 = 0
            if (r3 != 0) goto L8
            return r2
        L8:
            boolean r1 = r3 instanceof com.google.android.gms.internal.cast.C4376d
            if (r1 != 0) goto Ld
            return r2
        Ld:
            com.google.android.gms.internal.cast.d r3 = (com.google.android.gms.internal.cast.C4376d) r3
            return r0
    }

    public final int hashCode() {
            r0 = this;
            r0 = 506991(0x7bc6f, float:7.10446E-40)
            return r0
    }
}

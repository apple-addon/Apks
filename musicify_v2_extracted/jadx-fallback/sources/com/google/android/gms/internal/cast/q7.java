package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q7 implements com.google.android.gms.internal.cast.g7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.i7 f53254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f53255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object[] f53256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f53257d;

    public q7(com.google.android.gms.internal.cast.i7 r4, java.lang.String r5, java.lang.Object[] r6) {
            r3 = this;
            r3.<init>()
            r3.f53254a = r4
            r3.f53255b = r5
            r3.f53256c = r6
            r4 = 0
            char r4 = r5.charAt(r4)
            r6 = 55296(0xd800, float:7.7486E-41)
            if (r4 >= r6) goto L16
            r3.f53257d = r4
            return
        L16:
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r0 = 13
            r1 = 1
        L1b:
            int r2 = r1 + 1
            char r1 = r5.charAt(r1)
            if (r1 < r6) goto L2b
            r1 = r1 & 8191(0x1fff, float:1.1478E-41)
            int r1 = r1 << r0
            r4 = r4 | r1
            int r0 = r0 + 13
            r1 = r2
            goto L1b
        L2b:
            int r5 = r1 << r0
            r4 = r4 | r5
            r3.f53257d = r4
            return
    }

    @Override // com.google.android.gms.internal.cast.g7
    public final boolean a() {
            r1 = this;
            int r1 = r1.f53257d
            r0 = 2
            r1 = r1 & r0
            if (r1 != r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    @Override // com.google.android.gms.internal.cast.g7
    public final com.google.android.gms.internal.cast.i7 b() {
            r0 = this;
            com.google.android.gms.internal.cast.i7 r0 = r0.f53254a
            return r0
    }

    @Override // com.google.android.gms.internal.cast.g7
    public final int c() {
            r1 = this;
            int r1 = r1.f53257d
            r0 = r1 & 1
            if (r0 == 0) goto L8
            r1 = 1
            return r1
        L8:
            r0 = 4
            r1 = r1 & r0
            if (r1 != r0) goto Le
            r1 = 3
            return r1
        Le:
            r1 = 2
            return r1
    }
}

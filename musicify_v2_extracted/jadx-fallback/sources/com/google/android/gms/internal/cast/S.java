package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S implements com.google.android.gms.internal.cast.E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.cast.U f52983a;

    public S(com.google.android.gms.internal.cast.U r1) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.f52983a = r1
            return
    }

    @Override // com.google.android.gms.internal.cast.E
    public final void a() {
            r0 = this;
            com.google.android.gms.internal.cast.U r0 = r0.f52983a
            r0.b()
            return
    }

    @Override // com.google.android.gms.internal.cast.E
    public final void b() {
            r3 = this;
            com.google.android.gms.internal.cast.U r3 = r3.f52983a
            r3.getClass()
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            ge.b r1 = com.google.android.gms.internal.cast.U.f53000f
            java.lang.String r2 = "Stopping RouteDiscovery."
            r1.a(r2, r0)
            java.util.Map r0 = r3.f53003c
            r0.clear()
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            if (r0 != r1) goto L34
            com.google.android.gms.internal.cast.a0 r0 = r3.f53005e
            N4.m r1 = r0.f53057b
            if (r1 != 0) goto L2c
            android.content.Context r1 = r0.f53056a
            N4.m r1 = N4.m.d(r1)
            r0.f53057b = r1
        L2c:
            N4.m r0 = r0.f53057b
            if (r0 == 0) goto L33
            r0.j(r3)
        L33:
            return
        L34:
            com.google.android.gms.internal.cast.s0 r0 = new com.google.android.gms.internal.cast.s0
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            Re.G2 r1 = new Re.G2
            r2 = 1
            r1.<init>(r3, r2)
            r0.post(r1)
            return
    }
}

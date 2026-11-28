package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b7 implements Ve.InterfaceC2603f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.cast.C4363b2 f53088b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f53089a;

    static {
            com.google.android.gms.internal.cast.b2 r0 = new com.google.android.gms.internal.cast.b2
            r0.<init>()
            com.google.android.gms.internal.cast.b7.f53088b = r0
            return
    }

    public b7() {
            r4 = this;
            com.google.android.gms.internal.cast.a7 r0 = new com.google.android.gms.internal.cast.a7
            int r1 = com.google.android.gms.internal.cast.C4455m6.f53209a
            r1 = 2
            com.google.android.gms.internal.cast.h7[] r1 = new com.google.android.gms.internal.cast.h7[r1]
            com.google.android.gms.internal.cast.F6 r2 = com.google.android.gms.internal.cast.F6.f52906a
            r3 = 0
            r1[r3] = r2
            com.google.android.gms.internal.cast.b2 r2 = com.google.android.gms.internal.cast.b7.f53088b
            r3 = 1
            r1[r3] = r2
            r0.<init>(r1)
            r4.<init>()
            java.nio.charset.Charset r1 = com.google.android.gms.internal.cast.Q6.f52973a
            r4.f53089a = r0
            return
    }

    public /* synthetic */ b7(com.google.android.gms.internal.cast.C4377d0 r1) {
            r0 = this;
            r0.<init>()
            r0.f53089a = r1
            return
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(java.lang.Exception r3) {
            r2 = this;
            java.lang.Object r2 = r2.f53089a
            com.google.android.gms.internal.cast.d0 r2 = (com.google.android.gms.internal.cast.C4377d0) r2
            r2.getClass()
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]
            ge.b r0 = com.google.android.gms.internal.cast.C4377d0.f53100j
            java.lang.String r1 = "Fail to store SessionState"
            r0.c(r1, r3)
            r3 = 100
            r2.c(r3)
            return
    }
}

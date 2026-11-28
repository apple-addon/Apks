package com.apple.android.music.commerce.activities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39999c;

    public /* synthetic */ g(com.apple.android.music.commerce.activities.StoreBaseActivity r2, p308oi.l r3) {
            r1 = this;
            r0 = 0
            r1.f39997a = r0
            r1.<init>()
            r1.f39998b = r2
            r1.f39999c = r3
            return
    }

    public /* synthetic */ g(p090e0.g r1, p090e0.c r2, int r3) {
            r0 = this;
            r3 = 1
            r0.f39997a = r3
            r0.<init>()
            r0.f39998b = r1
            r0.f39999c = r2
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            java.lang.Object r0 = r2.f39999c
            java.lang.Object r1 = r2.f39998b
            int r2 = r2.f39997a
            switch(r2) {
                case 0: goto L1f;
                default: goto L9;
            }
        L9:
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            r2 = 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            e0.g r1 = (p090e0.g) r1
            e0.c r0 = (p090e0.c) r0
            p132g0.o.a(r1, r0, r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1f:
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            Nj.G r4 = (Nj.G) r4
            int r2 = com.apple.android.music.commerce.activities.StoreBaseActivity.f39972n0
            com.apple.android.music.commerce.activities.StoreBaseActivity r1 = (com.apple.android.music.commerce.activities.StoreBaseActivity) r1
            r1.getClass()
            Qg.e r2 = new Qg.e
            oi.l r0 = (p308oi.l) r0
            r3 = 2
            r2.<init>(r0, r3)
            r1.runOnUiThread(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}

package com.apple.android.music.commerce.activities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40002c;

    public /* synthetic */ h(Ck.I r2, com.apple.android.music.common.activity.BaseActivity r3) {
            r1 = this;
            r0 = 0
            r1.f40000a = r0
            r1.<init>()
            r1.f40001b = r3
            r1.f40002c = r2
            return
    }

    public /* synthetic */ h(java.lang.String r1, O0.i.a r2, int r3) {
            r0 = this;
            r3 = 1
            r0.f40000a = r3
            r0.<init>()
            r0.f40001b = r1
            r0.f40002c = r2
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            java.lang.Object r0 = r2.f40002c
            java.lang.Object r1 = r2.f40001b
            int r2 = r2.f40000a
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
            java.lang.String r1 = (java.lang.String) r1
            O0.i$a r0 = (O0.i.a) r0
            p242la.C5376t0.b(r2, r0, r1, r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1f:
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            Nj.G r4 = (Nj.G) r4
            int r2 = com.apple.android.music.commerce.activities.StoreBaseActivity.f39972n0
            com.apple.android.music.common.activity.BaseActivity r1 = (com.apple.android.music.common.activity.BaseActivity) r1
            I3.y r2 = new I3.y
            Ck.I r0 = (Ck.I) r0
            r3 = 2
            r2.<init>(r0, r3)
            r1.runOnUiThread(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}

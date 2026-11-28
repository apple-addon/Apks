package com.apple.android.music.common.activity;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3444j implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41323b;

    public /* synthetic */ RunnableC3444j(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f41322a = r2
            r0.f41323b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            java.lang.Object r0 = r4.f41323b
            int r4 = r4.f41322a
            switch(r4) {
                case 0: goto Ld;
                default: goto L7;
            }
        L7:
            ec.b r0 = (p102ec.b) r0
            p102ec.b.a(r0)
            return
        Ld:
            int r4 = com.apple.android.music.common.activity.BaseActivity.f41145R0
            com.apple.android.music.common.activity.BaseActivity r0 = (com.apple.android.music.common.activity.BaseActivity) r0
            Xa.c.e()
            p202ja.T0.h()
            ja.E0 r4 = p202ja.T0.e()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r2 = p202ja.T0.f60570n
            java.lang.Object r4 = r4.d(r2, r1)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.getClass()
            boolean r4 = p202ja.C5107c.h()
            ja.J r1 = p202ja.J.f60481a
            r1.getClass()
            ja.E0 r1 = p202ja.J.g()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r3 = p202ja.J.f60490j
            java.lang.Object r1 = r1.d(r3, r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            com.apple.android.music.common.activity.d r2 = new com.apple.android.music.common.activity.d
            r2.<init>(r0, r4, r1)
            r0.runOnUiThread(r2)
            return
    }
}

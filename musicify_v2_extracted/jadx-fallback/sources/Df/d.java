package Df;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements p468x2.InterfaceC6773q, I.o1, Dh.e, p152h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2860a;

    public d(float r2, float r3, I.AbstractC1262s r4) {
            r1 = this;
            int[] r0 = I.m1.f6799a
            if (r4 == 0) goto La
            I.k1 r0 = new I.k1
            r0.<init>(r2, r3, r4)
            goto Lf
        La:
            I.l1 r0 = new I.l1
            r0.<init>(r2, r3)
        Lf:
            r1.<init>()
            I.p1 r2 = new I.p1
            r2.<init>(r0)
            r1.f2860a = r2
            return
    }

    public /* synthetic */ d(java.lang.Object r1) {
            r0 = this;
            r0.f2860a = r1
            r0.<init>()
            return
    }

    @Override // I.o1, I.j1
    public boolean a() {
            r0 = this;
            java.lang.Object r0 = r0.f2860a
            I.p1 r0 = (I.p1) r0
            r0.getClass()
            r0 = 0
            return r0
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            java.lang.Object r0 = r0.f2860a
            com.apple.android.music.common.B r0 = (com.apple.android.music.common.B) r0
            java.lang.String r0 = r0.f40332d
            java.util.Objects.toString(r1)
            return
    }

    @Override // I.j1
    public long b(I.AbstractC1262s r1, I.AbstractC1262s r2, I.AbstractC1262s r3) {
            r0 = this;
            java.lang.Object r0 = r0.f2860a
            I.p1 r0 = (I.p1) r0
            long r0 = r0.b(r1, r2, r3)
            return r0
    }

    @Override // p152h.b
    public void c(java.lang.Object r5) {
            r4 = this;
            h.a r5 = (p152h.a) r5
            java.lang.Object r4 = r4.f2860a
            com.android.billingclient.api.ProxyBillingActivityV2 r4 = (com.android.billingclient.api.ProxyBillingActivityV2) r4
            r4.getClass()
            android.content.Intent r0 = r5.f58946b
            java.lang.String r1 = "ProxyBillingActivityV2"
            com.android.billingclient.api.d r2 = com.google.android.gms.internal.play_billing.C.e(r1, r0)
            int r2 = r2.f37672a
            android.os.ResultReceiver r3 = r4.f37620g0
            if (r3 == 0) goto L22
            if (r0 != 0) goto L1b
            r0 = 0
            goto L1f
        L1b:
            android.os.Bundle r0 = r0.getExtras()
        L1f:
            r3.send(r2, r0)
        L22:
            r0 = -1
            int r5 = r5.f58945a
            if (r5 != r0) goto L29
            if (r2 == 0) goto L2d
        L29:
            r5 = 5
            android.util.Log.isLoggable(r1, r5)
        L2d:
            r4.finish()
            return
    }

    @Override // I.j1
    public I.AbstractC1262s d(I.AbstractC1262s r1, I.AbstractC1262s r2, I.AbstractC1262s r3) {
            r0 = this;
            java.lang.Object r0 = r0.f2860a
            I.p1 r0 = (I.p1) r0
            I.s r0 = r0.d(r1, r2, r3)
            return r0
    }

    @Override // p468x2.InterfaceC6773q
    public p468x2.V f(android.view.View r1, p468x2.V r2) {
            r0 = this;
            int r1 = r2.a()
            java.lang.Object r0 = r0.f2860a
            com.google.android.material.snackbar.BaseTransientBottomBar r0 = (com.google.android.material.snackbar.BaseTransientBottomBar) r0
            r0.f55043n = r1
            int r1 = r2.b()
            r0.f55044o = r1
            int r1 = r2.c()
            r0.f55045p = r1
            r0.j()
            return r2
    }

    @Override // I.j1
    public I.AbstractC1262s h(long r7, I.AbstractC1262s r9, I.AbstractC1262s r10, I.AbstractC1262s r11) {
            r6 = this;
            java.lang.Object r6 = r6.f2860a
            r0 = r6
            I.p1 r0 = (I.p1) r0
            r1 = r7
            r3 = r9
            r4 = r10
            r5 = r11
            I.s r6 = r0.h(r1, r3, r4, r5)
            return r6
    }

    @Override // I.j1
    public I.AbstractC1262s i(long r7, I.AbstractC1262s r9, I.AbstractC1262s r10, I.AbstractC1262s r11) {
            r6 = this;
            java.lang.Object r6 = r6.f2860a
            r0 = r6
            I.p1 r0 = (I.p1) r0
            r1 = r7
            r3 = r9
            r4 = r10
            r5 = r11
            I.s r6 = r0.i(r1, r3, r4, r5)
            return r6
    }
}

package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Ve.g, p100ea.d, p152h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f11891a;

    public k() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f11891a = r0
            return
    }

    public k(E5.b r1, Ve.h r2) {
            r0 = this;
            r0.<init>()
            r0.f11891a = r2
            java.util.Objects.requireNonNull(r1)
            return
    }

    public /* synthetic */ k(java.lang.Object r1) {
            r0 = this;
            r0.f11891a = r1
            r0.<init>()
            return
    }

    public k(long[] r6) {
            r5 = this;
            r5.<init>()
            if (r6 == 0) goto L51
            int r0 = r6.length
            long[] r6 = java.util.Arrays.copyOf(r6, r0)
            F.D r0 = new F.D
            int r1 = r6.length
            r0.<init>(r1)
            int r1 = r0.f3662b
            if (r1 < 0) goto L4a
            int r2 = r6.length
            if (r2 != 0) goto L18
            goto L58
        L18:
            int r2 = r6.length
            int r2 = r2 + r1
            long[] r3 = r0.f3661a
            int r4 = r3.length
            if (r4 >= r2) goto L33
            int r4 = r3.length
            int r4 = r4 * 3
            int r4 = r4 / 2
            int r2 = java.lang.Math.max(r2, r4)
            long[] r2 = java.util.Arrays.copyOf(r3, r2)
            java.lang.String r3 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            r0.f3661a = r2
        L33:
            long[] r2 = r0.f3661a
            int r3 = r0.f3662b
            if (r1 == r3) goto L3e
            int r4 = r6.length
            int r4 = r4 + r1
            p242la.C5335f0.j(r2, r2, r4, r1, r3)
        L3e:
            int r3 = r6.length
            r4 = 0
            p242la.C5335f0.j(r6, r2, r1, r4, r3)
            int r1 = r0.f3662b
            int r6 = r6.length
            int r1 = r1 + r6
            r0.f3662b = r1
            goto L58
        L4a:
            java.lang.String r5 = ""
            E.a.m(r5)
            r5 = 0
            throw r5
        L51:
            F.D r0 = new F.D
            r6 = 16
            r0.<init>(r6)
        L58:
            r5.f11891a = r0
            return
    }

    @Override // p100ea.d
    public java.lang.String a(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "playlistName"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 2132019268(0x7f140844, float:1.9676866E38)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.Object r1 = r1.f11891a
            android.content.Context r1 = (android.content.Context) r1
            java.lang.String r1 = r1.getString(r0, r2)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
    }

    @Override // p100ea.d
    public java.lang.String b() {
            r1 = this;
            java.lang.Object r1 = r1.f11891a
            android.content.Context r1 = (android.content.Context) r1
            r0 = 2132017697(0x7f140221, float:1.967368E38)
            java.lang.String r1 = r1.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // p152h.b
    public void c(java.lang.Object r5) {
            r4 = this;
            h.a r5 = (p152h.a) r5
            java.lang.Object r4 = r4.f11891a
            com.android.billingclient.api.ProxyBillingActivityV2 r4 = (com.android.billingclient.api.ProxyBillingActivityV2) r4
            r4.getClass()
            android.content.Intent r0 = r5.f58946b
            java.lang.String r1 = "ProxyBillingActivityV2"
            com.android.billingclient.api.d r2 = com.google.android.gms.internal.play_billing.C.e(r1, r0)
            int r2 = r2.f37672a
            android.os.ResultReceiver r3 = r4.f37617d0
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

    @Override // p100ea.d
    public java.lang.String d(boolean r1, boolean r2, java.lang.String r3, int r4, int r5) {
            r0 = this;
            java.lang.Object r0 = r0.f11891a
            android.content.Context r0 = (android.content.Context) r0
            if (r3 == 0) goto L2d
            if (r2 == 0) goto L9
            goto L2d
        L9:
            if (r1 != 0) goto L1a
            r1 = 2132019335(0x7f140887, float:1.9677002E38)
            java.lang.Object[] r2 = new java.lang.Object[]{r3}
            java.lang.String r0 = r0.getString(r1, r2)
            kotlin.jvm.internal.l.d(r0)
            return r0
        L1a:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r1 = new java.lang.Object[]{r3, r1}
            r2 = 2132019334(0x7f140886, float:1.9677E38)
            java.lang.String r0 = r0.getString(r2, r1)
            kotlin.jvm.internal.l.d(r0)
            return r0
        L2d:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r2 = 2132019333(0x7f140885, float:1.9676998E38)
            java.lang.String r0 = r0.getString(r2, r1)
            kotlin.jvm.internal.l.d(r0)
            return r0
    }

    @Override // p100ea.d
    public java.lang.String e(int r3) {
            r2 = this;
            java.lang.Object r2 = r2.f11891a
            android.content.Context r2 = (android.content.Context) r2
            android.content.res.Resources r2 = r2.getResources()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1 = 2131886110(0x7f12001e, float:1.940679E38)
            java.lang.String r2 = r2.getQuantityString(r1, r3, r0)
            java.lang.String r3 = "getQuantityString(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
    }

    public float f(android.view.View r2, java.lang.String r3) {
            r1 = this;
            java.lang.Object r1 = r1.f11891a
            java.util.HashMap r1 = (java.util.HashMap) r1
            boolean r0 = r1.containsKey(r2)
            if (r0 != 0) goto Lb
            goto L2a
        Lb:
            java.lang.Object r1 = r1.get(r2)
            java.util.HashMap r1 = (java.util.HashMap) r1
            if (r1 == 0) goto L2a
            boolean r2 = r1.containsKey(r3)
            if (r2 != 0) goto L1a
            goto L2a
        L1a:
            java.lang.Object r1 = r1.get(r3)
            float[] r1 = (float[]) r1
            if (r1 != 0) goto L23
            goto L2a
        L23:
            int r2 = r1.length
            if (r2 <= 0) goto L2a
            r2 = 0
            r1 = r1[r2]
            return r1
        L2a:
            r1 = 2143289344(0x7fc00000, float:NaN)
            return r1
    }

    @Override // Ve.g
    public /* bridge */ /* synthetic */ void onSuccess(java.lang.Object r1) {
            r0 = this;
            java.lang.Void r1 = (java.lang.Void) r1
            java.lang.Object r0 = r0.f11891a
            Ve.h r0 = (Ve.h) r0
            r0.onCanceled()
            return
    }
}

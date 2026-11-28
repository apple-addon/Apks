package O4;

/* JADX INFO: renamed from: O4.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1791a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14707a;

    public /* synthetic */ C1791a(int r1) {
            r0 = this;
            r0.f14707a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            r0 = 0
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            int r6 = r6.f14707a
            switch(r6) {
                case 0: goto L5f;
                case 1: goto L40;
                case 2: goto L39;
                case 3: goto L34;
                case 4: goto L2d;
                case 5: goto L26;
                default: goto Lb;
            }
        Lb:
            I.p r7 = (I.C1257p) r7
            float r6 = r7.f6814a
            float r7 = r7.f6815b
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r3 = (long) r6
            int r6 = java.lang.Float.floatToRawIntBits(r7)
            long r6 = (long) r6
            r0 = 32
            long r3 = r3 << r0
            long r6 = r6 & r1
            long r6 = r6 | r3
            U0.c r0 = new U0.c
            r0.<init>(r6)
            return r0
        L26:
            s6.g$a r7 = (p377s6.C6263g.a) r7
            kotlin.Unit r6 = com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask.a(r7)
            return r6
        L2d:
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl r7 = (com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl) r7
            com.apple.mediaservices.amskit.accounts.ICookieProvider r6 = com.apple.mediaservices.amskit.accounts.AccountProvider.a(r7)
            return r6
        L34:
            java.lang.String r7 = (java.lang.String) r7
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L39:
            Q7.e r7 = (Q7.e) r7
            kotlin.Unit r6 = com.apple.android.music.mli.MLIViewModel.h(r7)
            return r6
        L40:
            p0.g0 r7 = (p311p0.g0) r7
            z1.c r6 = r7.f67633g
            java.lang.String r6 = r6.f86347b
            long r3 = r7.f67632f
            int r5 = p507z1.W.f86328c
            long r3 = r3 & r1
            int r3 = (int) r3
            int r6 = Fi.i.g(r3, r6)
            r3 = -1
            if (r6 == r3) goto L5e
            E1.h r0 = new E1.h
            long r3 = r7.f67632f
            long r1 = r1 & r3
            int r7 = (int) r1
            int r6 = r6 - r7
            r7 = 0
            r0.<init>(r7, r6)
        L5e:
            return r0
        L5f:
            android.content.Context r7 = (android.content.Context) r7
            java.lang.String r6 = "it"
            kotlin.jvm.internal.l.g(r7, r6)
            boolean r6 = r7 instanceof android.content.ContextWrapper
            if (r6 == 0) goto L70
            android.content.ContextWrapper r7 = (android.content.ContextWrapper) r7
            android.content.Context r0 = r7.getBaseContext()
        L70:
            return r0
    }
}

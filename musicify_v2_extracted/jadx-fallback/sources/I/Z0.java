package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6694a;

    public /* synthetic */ Z0(int r1) {
            r0 = this;
            r0.f6694a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            int r5 = r5.f6694a
            switch(r5) {
                case 0: goto L21;
                case 1: goto L11;
                case 2: goto La;
                default: goto L5;
            }
        L5:
            w1.L r6 = (p447w1.L) r6
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        La:
            com.apple.mediaservices.amskit.bindings.StringReferenceWrapper r6 = (com.apple.mediaservices.amskit.bindings.StringReferenceWrapper) r6
            java.lang.String r5 = com.apple.mediaservices.amskit.marketing.MarketingItemAction.a(r6)
            return r5
        L11:
            android.content.Context r6 = (android.content.Context) r6
            java.lang.String r5 = "it"
            kotlin.jvm.internal.l.g(r6, r5)
            boolean r5 = r6 instanceof android.app.Activity
            if (r5 == 0) goto L1f
            android.app.Activity r6 = (android.app.Activity) r6
            goto L20
        L1f:
            r6 = 0
        L20:
            return r6
        L21:
            O1.g r6 = (O1.g) r6
            I.p r5 = new I.p
            long r0 = r6.f14398a
            r2 = 32
            long r0 = r0 >> r2
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r6.f14398a
            long r1 = r1 & r3
            int r6 = (int) r1
            float r6 = java.lang.Float.intBitsToFloat(r6)
            r5.<init>(r0, r6)
            return r5
    }
}

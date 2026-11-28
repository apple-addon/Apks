package Ec;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3359a;

    public /* synthetic */ a(int r1) {
            r0 = this;
            r0.f3359a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            java.lang.String r0 = "it"
            int r5 = r5.f3359a
            switch(r5) {
                case 0: goto L63;
                case 1: goto L59;
                case 2: goto L38;
                case 3: goto L31;
                case 4: goto L20;
                default: goto L7;
            }
        L7:
            java.lang.String r6 = (java.lang.String) r6
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "{\"id\":\""
            r5.<init>(r0)
            r5.append(r6)
            java.lang.String r6 = "\",\"type\":\"social-profiles\"}"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            return r5
        L20:
            w1.L r6 = (p447w1.L) r6
            java.lang.String r5 = "$this$semantics"
            kotlin.jvm.internal.l.g(r6, r5)
            vi.l<java.lang.Object>[] r5 = p447w1.H.f80111a
            w1.K<kotlin.Unit> r5 = p447w1.D.f80073h
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r6.d(r5, r0)
            return r0
        L31:
            com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$OptionsBuilder r6 = (com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.OptionsBuilder) r6
            kotlin.Unit r5 = com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask.a(r6)
            return r5
        L38:
            p0.g0 r6 = (p311p0.g0) r6
            java.lang.Integer r5 = r6.c()
            if (r5 == 0) goto L57
            int r5 = r5.intValue()
            E1.h r0 = new E1.h
            long r1 = r6.f67632f
            int r6 = p507z1.W.f86328c
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r6 = (int) r1
            int r5 = r5 - r6
            r6 = 0
            r0.<init>(r6, r5)
            goto L58
        L57:
            r0 = 0
        L58:
            return r0
        L59:
            Fj.i r6 = (Fj.i) r6
            kotlin.jvm.internal.l.g(r6, r0)
            java.util.Iterator r5 = r6.iterator()
            return r5
        L63:
            java.lang.Byte r6 = (java.lang.Byte) r6
            com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r5 = com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.a(r6)
            return r5
    }
}

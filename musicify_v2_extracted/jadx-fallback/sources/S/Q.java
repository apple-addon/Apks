package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18653b;

    public /* synthetic */ Q(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18652a = r2
            r0.f18653b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            java.lang.Object r0 = r5.f18653b
            int r5 = r5.f18652a
            switch(r5) {
                case 0: goto L9c;
                case 1: goto L8b;
                case 2: goto L76;
                case 3: goto L65;
                case 4: goto L5c;
                case 5: goto L23;
                default: goto L7;
            }
        L7:
            xc.d r0 = (p477xc.d) r0
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r5 = "it"
            kotlin.jvm.internal.l.g(r6, r5)
            int r5 = java.lang.Integer.parseInt(r6)     // Catch: java.lang.Exception -> L17
            r0.f83757d = r5     // Catch: java.lang.Exception -> L17
            goto L20
        L17:
            r5 = move-exception
            r5.getMessage()
            wc.b$b r5 = p458wc.b.EnumC0873b.INITIALIZED
            r0.g(r5)
        L20:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L23:
            O1.h r6 = (O1.h) r6
            z0.E1 r5 = p312p1.C5675o0.f67966h
            m0.i r0 = (p251m0.C5429i) r0
            java.lang.Object r5 = p291o1.C5567i.a(r0, r5)
            O1.c r5 = (O1.c) r5
            long r1 = r6.f14399a
            float r1 = O1.h.c(r1)
            int r1 = r5.x0(r1)
            long r2 = r6.f14399a
            float r6 = O1.h.b(r2)
            int r5 = r5.x0(r6)
            long r1 = (long) r1
            r6 = 32
            long r1 = r1 << r6
            long r5 = (long) r5
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r3
            long r5 = r5 | r1
            O1.l r1 = new O1.l
            r1.<init>(r5)
            z0.C0 r5 = r0.f64708W
            r5.setValue(r1)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L5c:
            oi.l r0 = (p308oi.l) r0
            O1.l r6 = (O1.l) r6
            kotlin.Unit r5 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt.h(r0, r6)
            return r5
        L65:
            androidx.databinding.ViewDataBinding r6 = (androidx.databinding.ViewDataBinding) r6
            java.lang.String r5 = "$this$splitIntoCharacters"
            kotlin.jvm.internal.l.g(r6, r5)
            com.apple.android.music.player.A r0 = (com.apple.android.music.player.A) r0
            r0.getClass()
            com.apple.android.music.common.views.CustomTextView r5 = com.apple.android.music.player.A.w0(r6)
            return r5
        L76:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            int r6 = com.apple.android.music.connect.fragments.ReportConcernFragment.f42932c
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r5 = r0.get(r5)
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r5 = r5.getKey()
            return r5
        L8b:
            com.apple.android.music.storeapi.model.BagConfig r6 = (com.apple.android.music.storeapi.model.BagConfig) r6
            java.lang.String r5 = "storeConfig"
            kotlin.jvm.internal.l.g(r6, r5)
            com.apple.android.music.commerce.fragments.WelcomeUpsellFragment r0 = (com.apple.android.music.commerce.fragments.WelcomeUpsellFragment) r0
            java.lang.String r5 = r0.f40184H
            r0.o1()
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L9c:
            m1.y0$a r6 = (m1.y0.a) r6
            B0.c r0 = (B0.c) r0
            T[] r5 = r0.f755a
            int r6 = r0.f757c
            r0 = 0
        La5:
            if (r0 >= r6) goto Lb1
            r1 = r5[r0]
            m1.b0 r1 = (p252m1.InterfaceC5436b0) r1
            r1.n()
            int r0 = r0 + 1
            goto La5
        Lb1:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}

package E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3069a;

    public /* synthetic */ K(int r1) {
            r0 = this;
            r0.f3069a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            r0 = 0
            r1 = 0
            r2 = 1
            int r6 = r6.f3069a
            switch(r6) {
                case 0: goto L9b;
                case 1: goto L83;
                case 2: goto L70;
                case 3: goto L64;
                case 4: goto L3d;
                case 5: goto L30;
                case 6: goto L26;
                case 7: goto L1f;
                default: goto L8;
            }
        L8:
            V.x r7 = (V.InterfaceC2532x) r7
            int r6 = com.apple.android.music.concerts.ConcertHubRoomFragment.f42801e
            java.lang.String r6 = "$this$item"
            kotlin.jvm.internal.l.g(r7, r6)
            int r6 = r7.a()
            long r6 = Gj.C1149a.b(r6)
            V.c r0 = new V.c
            r0.<init>(r6)
            return r0
        L1f:
            com.apple.mediaservices.amskit.metrics.MetricsProvider$Event r7 = (com.apple.mediaservices.amskit.metrics.MetricsProvider.Event) r7
            kotlin.Unit r6 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.a(r7)
            return r6
        L26:
            android.os.Bundle r7 = (android.os.Bundle) r7
            java.lang.String r6 = "com.apple.android.music.playback.metadata.IN_LIBRARY"
            r7.putInt(r6, r2)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L30:
            android.content.Context r7 = (android.content.Context) r7
            java.lang.String r6 = "context"
            kotlin.jvm.internal.l.g(r7, r6)
            com.apple.android.music.common.views.ContentArtDancingBarView r6 = new com.apple.android.music.common.views.ContentArtDancingBarView
            r6.<init>(r7)
            return r6
        L3d:
            o5.a r7 = (p295o5.a) r7
            java.lang.String r6 = "_connection"
            kotlin.jvm.internal.l.g(r7, r6)
            java.lang.String r6 = "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)"
            o5.c r6 = r7.J0(r6)
            boolean r7 = r6.H0()     // Catch: java.lang.Throwable -> L56
            if (r7 == 0) goto L58
            long r0 = r6.n0(r1)     // Catch: java.lang.Throwable -> L56
            int r1 = (int) r0
            goto L58
        L56:
            r7 = move-exception
            goto L60
        L58:
            r6.close()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
            return r6
        L60:
            r6.close()
            throw r7
        L64:
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            int r6 = -r6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            return r6
        L70:
            android.view.View r7 = (android.view.View) r7
            java.lang.String r6 = "it"
            kotlin.jvm.internal.l.g(r7, r6)
            android.view.ViewParent r6 = r7.getParent()
            boolean r7 = r6 instanceof android.view.View
            if (r7 == 0) goto L82
            r0 = r6
            android.view.View r0 = (android.view.View) r0
        L82:
            return r0
        L83:
            O1.j r7 = (O1.j) r7
            I.p r6 = new I.p
            long r0 = r7.f14400a
            r7 = 32
            long r2 = r0 >> r7
            int r7 = (int) r2
            float r7 = (float) r7
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            float r0 = (float) r0
            r6.<init>(r7, r0)
            return r6
        L9b:
            java.lang.String r6 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"
            kotlin.jvm.internal.l.e(r7, r6)
            java.util.List r7 = (java.util.List) r7
            E1.L r6 = new E1.L
            java.lang.Object r1 = r7.get(r1)
            L0.u r3 = p507z1.H.f86247a
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r5 = kotlin.jvm.internal.l.c(r1, r4)
            if (r5 == 0) goto Lb4
        Lb2:
            r1 = r0
            goto Lc0
        Lb4:
            if (r1 == 0) goto Lb2
            java.lang.Object r3 = r3.f11357b
            oi.l r3 = (p308oi.l) r3
            java.lang.Object r1 = r3.invoke(r1)
            z1.c r1 = (p507z1.C7015c) r1
        Lc0:
            kotlin.jvm.internal.l.d(r1)
            java.lang.Object r7 = r7.get(r2)
            int r2 = p507z1.W.f86328c
            L0.u r2 = p507z1.H.f86261p
            boolean r3 = kotlin.jvm.internal.l.c(r7, r4)
            if (r3 == 0) goto Ld3
        Ld1:
            r7 = r0
            goto Ldf
        Ld3:
            if (r7 == 0) goto Ld1
            java.lang.Object r2 = r2.f11357b
            oi.l r2 = (p308oi.l) r2
            java.lang.Object r7 = r2.invoke(r7)
            z1.W r7 = (p507z1.W) r7
        Ldf:
            kotlin.jvm.internal.l.d(r7)
            long r2 = r7.f86329a
            r6.<init>(r1, r2, r0)
            return r6
    }
}

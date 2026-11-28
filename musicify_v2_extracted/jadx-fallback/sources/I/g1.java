package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6766a;

    public /* synthetic */ g1(int r1) {
            r0 = this;
            r0.f6766a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r4 = r4.f6766a
            switch(r4) {
                case 0: goto L8a;
                case 1: goto L67;
                case 2: goto L5c;
                case 3: goto L55;
                case 4: goto L43;
                case 5: goto L22;
                case 6: goto L1d;
                case 7: goto L16;
                default: goto L5;
            }
        L5:
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Float"
            kotlin.jvm.internal.l.e(r5, r4)
            java.lang.Float r5 = (java.lang.Float) r5
            float r4 = r5.floatValue()
            K1.a r5 = new K1.a
            r5.<init>(r4)
            return r5
        L16:
            com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings$Result r5 = (com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings.Result) r5
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Result r4 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.a(r5)
            return r4
        L1d:
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L22:
            o5.a r5 = (p295o5.a) r5
            java.lang.String r4 = "_connection"
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)"
            o5.c r4 = r5.J0(r4)
            r4.H0()     // Catch: java.lang.Throwable -> L3e
            int r5 = D0.n.g(r5)     // Catch: java.lang.Throwable -> L3e
            r4.close()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            return r4
        L3e:
            r5 = move-exception
            r4.close()
            throw r5
        L43:
            S0.f r5 = (S0.f) r5
            java.lang.String r4 = "$this$drawWithCache"
            kotlin.jvm.internal.l.g(r5, r4)
            Dc.a r4 = new Dc.a
            r0 = 4
            r4.<init>(r0)
            lh.f r4 = r5.b(r4)
            return r4
        L55:
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            kotlin.Unit r4 = com.apple.android.music.settings2.model.SettingsViewModel.r(r5)
            return r4
        L5c:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r4 = r5.booleanValue()
            kotlin.Unit r4 = com.apple.android.music.settings2.model.AccountSettingsViewModel.g(r4)
            return r4
        L67:
            java.lang.Object r4 = M0.n.f11908c
            monitor-enter(r4)
            java.lang.Object r0 = M0.n.f11914i     // Catch: java.lang.Throwable -> L82
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L82
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L82
            r2 = 0
        L74:
            if (r2 >= r1) goto L84
            java.lang.Object r3 = r0.get(r2)     // Catch: java.lang.Throwable -> L82
            oi.l r3 = (p308oi.l) r3     // Catch: java.lang.Throwable -> L82
            r3.invoke(r5)     // Catch: java.lang.Throwable -> L82
            int r2 = r2 + 1
            goto L74
        L82:
            r5 = move-exception
            goto L88
        L84:
            monitor-exit(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L88:
            monitor-exit(r4)
            throw r5
        L8a:
            U0.d r5 = (U0.d) r5
            I.r r4 = new I.r
            float r0 = r5.f21745a
            float r1 = r5.f21748d
            float r2 = r5.f21746b
            float r5 = r5.f21747c
            r4.<init>(r0, r2, r5, r1)
            return r4
    }
}

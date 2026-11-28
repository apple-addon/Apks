package D0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2462b;

    public /* synthetic */ b(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2461a = r2
            r0.f2462b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            r0 = 0
            r1 = 0
            int r2 = r6.f2461a
            switch(r2) {
                case 0: goto L13d;
                case 1: goto L11e;
                case 2: goto L116;
                case 3: goto L10a;
                case 4: goto Lbd;
                case 5: goto Lb2;
                case 6: goto L9c;
                case 7: goto L71;
                case 8: goto L65;
                case 9: goto L43;
                default: goto L7;
            }
        L7:
            java.lang.Object r6 = r6.f2462b
            z0.U0 r6 = (p506z0.U0) r6
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            java.lang.String r0 = "Recomposer effect job completed"
            java.util.concurrent.CancellationException r0 = L0.a.c(r0, r7)
            java.lang.Object r2 = r6.f85932d
            monitor-enter(r2)
            Nj.r0 r3 = r6.f85933e     // Catch: java.lang.Throwable -> L30
            if (r3 == 0) goto L32
            Qj.y0 r4 = r6.f85949v     // Catch: java.lang.Throwable -> L30
            z0.U0$d r5 = z0.U0.d.ShuttingDown     // Catch: java.lang.Throwable -> L30
            r4.setValue(r5)     // Catch: java.lang.Throwable -> L30
            r3.a(r0)     // Catch: java.lang.Throwable -> L30
            r6.f85946s = r1     // Catch: java.lang.Throwable -> L30
            com.apple.android.music.social.fragments.onboarding.r r0 = new com.apple.android.music.social.fragments.onboarding.r     // Catch: java.lang.Throwable -> L30
            r1 = 2
            r0.<init>(r6, r1, r7)     // Catch: java.lang.Throwable -> L30
            r3.G(r0)     // Catch: java.lang.Throwable -> L30
            goto L3d
        L30:
            r6 = move-exception
            goto L41
        L32:
            r6.f85934f = r0     // Catch: java.lang.Throwable -> L30
            Qj.y0 r6 = r6.f85949v     // Catch: java.lang.Throwable -> L30
            z0.U0$d r7 = z0.U0.d.ShutDown     // Catch: java.lang.Throwable -> L30
            r6.setValue(r7)     // Catch: java.lang.Throwable -> L30
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L30
        L3d:
            monitor-exit(r2)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L41:
            monitor-exit(r2)
            throw r6
        L43:
            m1.A r7 = (p252m1.A) r7
            java.lang.String r0 = "coordinates"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = 0
            long r0 = r7.I(r0)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r7 = (int) r0
            float r7 = java.lang.Float.intBitsToFloat(r7)
            java.lang.Object r6 = r6.f2462b
            z0.q0 r6 = (p506z0.InterfaceC6995q0) r6
            r6.o(r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L65:
            R0.d r7 = (R0.d) r7
            java.lang.Object r6 = r6.f2462b
            l0.b1 r6 = (p233l0.b1) r6
            r6.v2()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L71:
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Object r6 = r6.f2462b
            dk.f r6 = (p088dk.f) r6
            java.lang.String[] r1 = r6.f56966f
            r1 = r1[r7]
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            dk.e[] r6 = r6.f56967g
            r6 = r6[r7]
            java.lang.String r6 = r6.h()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
        L9c:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            int r0 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
            java.lang.Object r6 = r6.f2462b
            com.apple.android.music.settings2.fragment.AccountSettingsFragment r6 = (com.apple.android.music.settings2.fragment.AccountSettingsFragment) r6
            com.apple.android.music.settings2.model.AccountSettingsViewModel r6 = r6.s1()
            r6.setDiscoverableByContact(r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Lb2:
            java.lang.Object r6 = r6.f2462b
            Y7.d r6 = (Y7.d) r6
            android.view.View r7 = (android.view.View) r7
            kotlin.Unit r6 = com.apple.android.music.radio2.RadioEpoxyController.a(r6, r7)
            return r6
        Lbd:
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r2 = "cip_code_engagementCheckInProgress"
            boolean r2 = kotlin.jvm.internal.l.c(r7, r2)
            java.lang.Object r6 = r6.f2462b
            com.apple.android.music.commerce.fragments.StorePageFragment r6 = (com.apple.android.music.commerce.fragments.StorePageFragment) r6
            if (r2 == 0) goto Ld3
            com.apple.android.music.common.views.Loader r6 = r6.f40139e
            if (r6 == 0) goto L107
            r6.e(r0)
            goto L107
        Ld3:
            if (r7 != 0) goto Ldd
            com.apple.android.music.common.views.Loader r6 = r6.f40139e
            if (r6 == 0) goto L107
            r6.b()
            goto L107
        Ldd:
            androidx.lifecycle.d0 r7 = r6.f40144k
            java.lang.Object r0 = r7.getValue()
            com.apple.android.music.commerce.WebViewModel r0 = (com.apple.android.music.commerce.WebViewModel) r0
            java.lang.String r0 = r0.getPageType()
            java.lang.String r2 = "subscribe"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L103
            java.lang.Object r7 = r7.getValue()
            com.apple.android.music.commerce.WebViewModel r7 = (com.apple.android.music.commerce.WebViewModel) r7
            java.lang.String r7 = r7.getPageType()
            java.lang.String r0 = "contextualUpsell"
            boolean r7 = kotlin.jvm.internal.l.c(r7, r0)
            if (r7 == 0) goto L107
        L103:
            r7 = 1
            r6.n1(r1, r1, r7)
        L107:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L10a:
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            java.lang.Object r6 = r6.f2462b
            Ah.b r6 = (Ah.b) r6
            r6.dispose()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L116:
            java.lang.Integer r7 = (java.lang.Integer) r7
            r7.intValue()
            java.lang.Object r6 = r6.f2462b
            return r6
        L11e:
            U0.c r7 = (U0.c) r7
            java.lang.Object r6 = r6.f2462b
            K.Z r6 = (K.Z) r6
            oi.a<kotlin.Unit> r7 = r6.f9566o0
            if (r7 == 0) goto L12b
            r7.invoke()
        L12b:
            boolean r7 = r6.f9567p0
            if (r7 == 0) goto L13a
            z0.E1 r7 = p312p1.C5675o0.l
            java.lang.Object r6 = p291o1.C5567i.a(r6, r7)
            d1.a r6 = (p069d1.a) r6
            r6.a(r0)
        L13a:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L13d:
            java.lang.Object r6 = r6.f2462b
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.contains(r7)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
    }
}

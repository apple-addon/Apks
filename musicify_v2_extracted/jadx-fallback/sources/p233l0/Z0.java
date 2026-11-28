package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z0 implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f63129b;

    public /* synthetic */ Z0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f63128a = r2
            r0.f63129b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r7, java.lang.Object r8, java.lang.Object r9) {
            r6 = this;
            java.lang.Object r0 = r6.f63129b
            int r6 = r6.f63128a
            java.lang.Integer r7 = (java.lang.Integer) r7
            switch(r6) {
                case 0: goto L70;
                default: goto L9;
            }
        L9:
            int r6 = r7.intValue()
            java.util.List r8 = (java.util.List) r8
            android.os.Bundle r9 = (android.os.Bundle) r9
            java.lang.String r7 = "entities"
            kotlin.jvm.internal.l.g(r8, r7)
            java.lang.String r7 = "extras"
            kotlin.jvm.internal.l.g(r9, r7)
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            int r1 = com.apple.android.music.replayinapp.ReplayInAppFragment.f48404e
            com.apple.android.music.replayinapp.ReplayInAppFragment r0 = (com.apple.android.music.replayinapp.ReplayInAppFragment) r0
            com.apple.android.music.replayinapp.ReplayInAppViewModel r1 = r0.t1()
            Qj.x0 r1 = r1.getSelectedTabStateFlow()
            java.lang.Object r1 = r1.getValue()
            wa.B0 r1 = (p456wa.B0) r1
            if (r1 == 0) goto L39
            java.lang.String r1 = r1.getId()
            goto L3a
        L39:
            r1 = 0
        L3a:
            java.lang.String r2 = "intent_key_tab_id"
            r7.putString(r2, r1)
            com.apple.android.music.replayinapp.ReplayInAppViewModel r1 = r0.t1()
            Qj.x0 r1 = r1.getSelectedTabStateFlow()
            java.lang.Object r1 = r1.getValue()
            wa.B0 r1 = (p456wa.B0) r1
            if (r1 == 0) goto L65
            java.lang.String r2 = "intent_key_selected_year"
            int r3 = r1.getYear()
            r7.putInt(r2, r3)
            boolean r2 = r1 instanceof p456wa.C6690m
            if (r2 == 0) goto L65
            wa.m r1 = (p456wa.C6690m) r1
            java.lang.String r2 = "intent_key_selected_month"
            int r1 = r1.f82109f
            r7.putInt(r2, r1)
        L65:
            r7.putAll(r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            r0.onLockupClicked(r6, r8, r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L70:
            int r6 = r7.intValue()
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r7 = r8.intValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r8 = r9.booleanValue()
            l0.b1 r0 = (p233l0.b1) r0
            if (r8 == 0) goto L8d
            l0.m1 r9 = r0.f63153Q
            k0.e r9 = r9.f63325a
            k0.b r9 = r9.b()
            goto L93
        L8d:
            l0.m1 r9 = r0.f63153Q
            k0.b r9 = r9.d()
        L93:
            long r1 = r9.f61739d
            boolean r3 = r0.f63157W
            if (r3 == 0) goto Le6
            int r3 = java.lang.Math.min(r6, r7)
            if (r3 < 0) goto Le6
            int r3 = java.lang.Math.max(r6, r7)
            java.lang.CharSequence r9 = r9.f61738c
            int r9 = r9.length()
            if (r3 <= r9) goto Lac
            goto Le6
        Lac:
            int r9 = p507z1.W.f86328c
            r9 = 32
            long r3 = r1 >> r9
            int r9 = (int) r3
            r3 = 1
            if (r6 != r9) goto Lc0
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r4
            int r9 = (int) r1
            if (r7 != r9) goto Lc0
            goto Le7
        Lc0:
            long r1 = Nj.C1727u0.d(r6, r7)
            if (r8 != 0) goto Ld1
            if (r6 != r7) goto Lc9
            goto Ld1
        Lc9:
            m0.q r6 = r0.f63155U
            m0.L r7 = p251m0.L.Selection
            r6.w(r7)
            goto Ld8
        Ld1:
            m0.q r6 = r0.f63155U
            m0.L r7 = p251m0.L.None
            r6.w(r7)
        Ld8:
            if (r8 == 0) goto Le0
            l0.m1 r6 = r0.f63153Q
            r6.k(r1)
            goto Le7
        Le0:
            l0.m1 r6 = r0.f63153Q
            r6.j(r1)
            goto Le7
        Le6:
            r3 = 0
        Le7:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r3)
            return r6
    }
}

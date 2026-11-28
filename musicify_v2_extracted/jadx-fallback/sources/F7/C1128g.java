package F7;

/* JADX INFO: renamed from: F7.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1128g implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3999b;

    public /* synthetic */ C1128g(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f3998a = r2
            r0.f3999b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r18 = this;
            r0 = r18
            java.lang.Object r1 = r0.f3999b
            int r0 = r0.f3998a
            switch(r0) {
                case 0: goto L1e3;
                case 1: goto L1dc;
                case 2: goto L1c3;
                case 3: goto L1b9;
                case 4: goto L1af;
                case 5: goto L19e;
                case 6: goto L189;
                case 7: goto L17b;
                case 8: goto L173;
                case 9: goto L155;
                case 10: goto L14a;
                default: goto L9;
            }
        L9:
            m0.q r1 = (p251m0.q) r1
            l0.m1 r0 = r1.f64740a
            k0.b r0 = r0.d()
            long r2 = r0.f61739d
            boolean r0 = p507z1.W.d(r2)
            z0.C0 r2 = r1.f64758t
            if (r0 == 0) goto L25
            java.lang.Object r3 = r2.getValue()
            m0.L r3 = (p251m0.L) r3
            m0.L r4 = p251m0.L.Cursor
            if (r3 == r4) goto L31
        L25:
            if (r0 != 0) goto L148
            java.lang.Object r0 = r2.getValue()
            m0.L r0 = (p251m0.L) r0
            m0.L r2 = p251m0.L.Selection
            if (r0 != r2) goto L148
        L31:
            b0.F0 r0 = r1.l()
            if (r0 != 0) goto L148
            z0.C0 r0 = r1.l
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L148
            m1.A r0 = r1.q()
            if (r0 != 0) goto L4d
            goto L148
        L4d:
            U0.d r2 = p311p0.Y.b(r0)
            long r3 = r2.f()
            long r3 = r0.I(r3)
            long r5 = r2.e()
            U0.d r0 = L0.a.e(r3, r5)
            m1.A r2 = r1.q()
            if (r2 == 0) goto L13d
            l0.m1 r3 = r1.f64740a
            k0.b r3 = r3.d()
            long r4 = r3.f61739d
            boolean r4 = p507z1.W.d(r4)
            if (r4 == 0) goto L8b
            U0.d r1 = r1.k()
            long r3 = r1.f()
            long r2 = r2.I(r3)
            long r4 = r1.e()
            U0.d r1 = L0.a.e(r2, r4)
            goto L131
        L8b:
            r4 = 1
            long r4 = r1.o(r4)
            long r4 = r2.I(r4)
            r6 = 0
            long r6 = r1.o(r6)
            long r6 = r2.I(r6)
            l0.l1 r1 = r1.f64741b
            z1.Q r1 = r1.c()
            if (r1 != 0) goto La9
            U0.d r1 = U0.d.f21744e
            goto L131
        La9:
            long r8 = r3.f61739d
            r3 = 32
            long r10 = r8 >> r3
            int r10 = (int) r10
            U0.d r10 = r1.c(r10)
            r11 = 0
            int r12 = java.lang.Float.floatToRawIntBits(r11)
            long r12 = (long) r12
            float r10 = r10.f21746b
            int r10 = java.lang.Float.floatToRawIntBits(r10)
            long r14 = (long) r10
            long r12 = r12 << r3
            r16 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r14 = r14 & r16
            long r12 = r12 | r14
            long r12 = r2.I(r12)
            long r12 = r12 & r16
            int r10 = (int) r12
            float r10 = java.lang.Float.intBitsToFloat(r10)
            long r8 = r8 & r16
            int r8 = (int) r8
            U0.d r1 = r1.c(r8)
            int r8 = java.lang.Float.floatToRawIntBits(r11)
            long r8 = (long) r8
            float r1 = r1.f21746b
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            long r11 = (long) r1
            long r8 = r8 << r3
            long r11 = r11 & r16
            long r8 = r8 | r11
            long r1 = r2.I(r8)
            long r1 = r1 & r16
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            long r8 = r4 >> r3
            int r2 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r2)
            long r11 = r6 >> r3
            int r3 = (int) r11
            float r9 = java.lang.Float.intBitsToFloat(r3)
            float r8 = java.lang.Math.min(r8, r9)
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r3 = java.lang.Float.intBitsToFloat(r3)
            float r2 = java.lang.Math.max(r2, r3)
            float r1 = java.lang.Math.min(r10, r1)
            long r3 = r4 & r16
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            long r4 = r6 & r16
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r3 = java.lang.Math.max(r3, r4)
            U0.d r4 = new U0.d
            r4.<init>(r8, r1, r2, r3)
            r1 = r4
        L131:
            boolean r2 = r1.i(r0)
            if (r2 != 0) goto L138
            goto L148
        L138:
            U0.d r0 = r1.g(r0)
            goto L149
        L13d:
            java.lang.String r0 = "textLayoutCoordinates should not be null."
            R.d.d(r0)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
        L148:
            r0 = 0
        L149:
            return r0
        L14a:
            lb.b r1 = (p243lb.b) r1
            ai.t r0 = r1.f64301h
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.storeapi.stores.EncryptedKeyStore r0 = (com.apple.android.music.storeapi.stores.EncryptedKeyStore) r0
            return r0
        L155:
            l0.b1 r1 = (p233l0.b1) r1
            boolean r0 = r1.w2()
            if (r0 != 0) goto L169
            K.l0 r0 = r1.f63163c0
            boolean r2 = r0.f14366H
            if (r2 == 0) goto L169
            r2 = 7
            T0.I r0 = r0.f9735X
            r0.v(r2)
        L169:
            m0.q r0 = r1.f63155U
            m0.L r1 = p251m0.L.Selection
            r0.w(r1)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L173:
            oi.a r1 = (p308oi.a) r1
            r1.invoke()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L17b:
            int r0 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            com.apple.android.music.social.fragments.SocialProfileFragment r1 = (com.apple.android.music.social.fragments.SocialProfileFragment) r1
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r1 = r1.f50069c
            r1.setValue(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L189:
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r1 = (com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment) r1
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r0 = r1.f49280b
            if (r0 == 0) goto L19b
            androidx.fragment.app.t r1 = r1.requireActivity()
            java.lang.String r2 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.onCancelSubClicked(r1)
        L19b:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L19e:
            int r0 = com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment.f48885o0
            ic.a r0 = new ic.a
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r1 = (com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment) r1
            androidx.fragment.app.t r2 = r1.getActivity()
            r1.getParentFragment()
            r0.<init>(r2)
            return r0
        L1af:
            int r0 = com.apple.android.music.library2.LibraryRecyclerContentFragment.f44101d0
            com.apple.android.music.library2.LibraryRecyclerContentFragment r1 = (com.apple.android.music.library2.LibraryRecyclerContentFragment) r1
            r1.B0()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L1b9:
            int r0 = com.apple.android.music.connect.fragments.ReportConcernFragment.f42932c
            com.apple.android.music.connect.fragments.ReportConcernFragment r1 = (com.apple.android.music.connect.fragments.ReportConcernFragment) r1
            r1.finish()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L1c3:
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            ja.E0 r0 = new ja.E0
            vi.l<java.lang.Object>[] r2 = p202ja.C0.f60403a
            com.apple.android.music.AppleMusicApplication r1 = (com.apple.android.music.AppleMusicApplication) r1
            N2.c r2 = p202ja.C0.f60406d
            vi.l<java.lang.Object>[] r3 = p202ja.C0.f60403a
            r4 = 2
            r3 = r3[r4]
            java.lang.Object r1 = r2.a(r1, r3)
            K2.i r1 = (K2.InterfaceC1581i) r1
            r0.<init>(r1)
            return r0
        L1dc:
            androidx.work.Worker r1 = (androidx.work.Worker) r1
            M5.k r0 = androidx.work.Worker.e(r1)
            return r0
        L1e3:
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r1 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel) r1
            Qj.g r0 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.k(r1)
            return r0
    }
}

package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6667b;

    public /* synthetic */ Q(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6666a = r2
            r0.f6667b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r22 = this;
            r0 = r22
            r1 = 0
            r2 = 3
            r3 = 0
            r4 = 1
            int r5 = r0.f6666a
            switch(r5) {
                case 0: goto L1dd;
                case 1: goto L116;
                case 2: goto L10d;
                case 3: goto Lf3;
                case 4: goto Lea;
                case 5: goto Lcd;
                case 6: goto Lbd;
                case 7: goto Laf;
                case 8: goto L9c;
                case 9: goto L8c;
                case 10: goto L69;
                case 11: goto L27;
                case 12: goto L1b;
                default: goto Lb;
            }
        Lb:
            int r1 = com.apple.android.music.radio3.RadioFragment.f48273c
            java.lang.Object r0 = r0.f6667b
            com.apple.android.music.radio3.RadioFragment r0 = (com.apple.android.music.radio3.RadioFragment) r0
            com.apple.android.music.radio3.RadioViewModel r0 = r0.t1()
            r0.reload()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L1b:
            int r1 = com.apple.android.music.profiles2.ArtistFragment.f47871f
            java.lang.Object r0 = r0.f6667b
            com.apple.android.music.profiles2.ArtistFragment r0 = (com.apple.android.music.profiles2.ArtistFragment) r0
            com.apple.android.music.metrics.c.i(r0, r3)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L27:
            z0.E1 r1 = p312p1.C5675o0.f67977t
            java.lang.Object r0 = r0.f6667b
            l0.b1 r0 = (p233l0.b1) r0
            java.lang.Object r1 = p291o1.C5567i.a(r0, r1)
            p1.r1 r1 = (p312p1.r1) r1
            r0.f63167g0 = r1
            m0.q r1 = r0.f63155U
            boolean r4 = r0.w2()
            r1.f64743d = r4
            boolean r1 = r0.w2()
            if (r1 == 0) goto L57
            Nj.J0 r1 = r0.f63168h0
            if (r1 != 0) goto L57
            Nj.G r1 = r0.f2()
            l0.d1 r4 = new l0.d1
            r4.<init>(r0, r3)
            Nj.J0 r1 = Nj.C1699g.c(r1, r3, r3, r4, r2)
            r0.f63168h0 = r1
            goto L66
        L57:
            boolean r1 = r0.w2()
            if (r1 != 0) goto L66
            Nj.J0 r1 = r0.f63168h0
            if (r1 == 0) goto L64
            r1.a(r3)
        L64:
            r0.f63168h0 = r3
        L66:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L69:
            java.lang.Object r0 = r0.f6667b
            U.L r0 = (U.L) r0
            int r1 = r0.h()
            r2 = 0
            if (r1 <= 0) goto L75
            goto L87
        L75:
            int r0 = r0.i()
            float r0 = (float) r0
            float r1 = p221k8.A0.f61901a
            r1 = 1123024896(0x42f00000, float:120.0)
            float r0 = r0 / r1
            r1 = 1065353216(0x3f800000, float:1.0)
            float r0 = r1 - r0
            float r2 = p425ui.j.g(r0, r2, r1)
        L87:
            java.lang.Float r0 = java.lang.Float.valueOf(r2)
            return r0
        L8c:
            java.lang.Object r0 = r0.f6667b
            h0.o r0 = (p153h0.o) r0
            boolean r1 = r0.f14366H
            if (r1 == 0) goto L99
            e0.c r0 = p153h0.j.a(r0)
            goto L9b
        L99:
            e0.c r0 = p090e0.c.f57065b
        L9b:
            return r0
        L9c:
            java.lang.Object r0 = r0.f6667b
            g8.a r0 = (p140g8.a) r0
            long r0 = r0.f58664b
            float r0 = O1.p.c(r0)
            int r0 = p347qi.a.b(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        Laf:
            java.lang.Object r0 = r0.f6667b
            com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment r0 = (com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment) r0
            Sb.s1 r0 = r0.f50149f
            if (r0 == 0) goto Lba
            Sb.InterfaceC2238m1.a(r0, r3, r2)
        Lba:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Lbd:
            int r2 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
            java.lang.Object r0 = r0.f6667b
            com.apple.android.music.settings2.fragment.AccountSettingsFragment r0 = (com.apple.android.music.settings2.fragment.AccountSettingsFragment) r0
            com.apple.android.music.settings2.model.AccountSettingsViewModel r0 = r0.s1()
            r0.setSignOutDialogOpen(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Lcd:
            int r1 = com.apple.android.music.profiles.CuratorLabelFragment.f47557c
            java.lang.Object r0 = r0.f6667b
            com.apple.android.music.profiles.CuratorLabelFragment r0 = (com.apple.android.music.profiles.CuratorLabelFragment) r0
            com.apple.android.music.profiles.GenericProfileViewModel r0 = r0.t1()
            java.lang.Integer r0 = r0.getType()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unknown PageType for contentType: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
        Lea:
            java.lang.Object r0 = r0.f6667b
            com.apple.android.music.mli.MLIViewModel$a r0 = (com.apple.android.music.mli.MLIViewModel.a) r0
            kotlin.Unit r0 = com.apple.android.music.mli.MLIViewModel.e(r0)
            return r0
        Lf3:
            java.lang.Object r0 = r0.f6667b
            b0.T1 r0 = (p024b0.T1) r0
            if (r0 == 0) goto L108
            K.k1 r1 = new K.k1
            r1.<init>(r0, r4)
            java.lang.Object r0 = r1.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
        L108:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L10d:
            java.lang.Object r0 = r0.f6667b
            oi.a r0 = (p308oi.a) r0
            kotlin.Unit r0 = com.apple.android.music.settings2.model.SettingsViewModel.g(r0)
            return r0
        L116:
            java.lang.Object r0 = r0.f6667b
            r3 = r0
            M0.t r3 = (M0.t) r3
        L11b:
            java.lang.Object r5 = r3.f11930g
            monitor-enter(r5)
            boolean r0 = r3.f11926c     // Catch: java.lang.Throwable -> L1bf
            if (r0 != 0) goto L1c3
            r3.f11926c = r4     // Catch: java.lang.Throwable -> L1bf
            B0.c<M0.t$a> r0 = r3.f11929f     // Catch: java.lang.Throwable -> L1ac
            T[] r6 = r0.f755a     // Catch: java.lang.Throwable -> L1ac
            int r0 = r0.f757c     // Catch: java.lang.Throwable -> L1ac
            r7 = r1
        L12b:
            if (r7 >= r0) goto L1b0
            r8 = r6[r7]     // Catch: java.lang.Throwable -> L1ac
            M0.t$a r8 = (M0.t.a) r8     // Catch: java.lang.Throwable -> L1ac
            F.L<java.lang.Object> r9 = r8.f11940g     // Catch: java.lang.Throwable -> L1ac
            java.lang.Object[] r10 = r9.f3555b     // Catch: java.lang.Throwable -> L1ac
            long[] r11 = r9.f3554a     // Catch: java.lang.Throwable -> L1ac
            int r12 = r11.length     // Catch: java.lang.Throwable -> L1ac
            int r12 = r12 + (-2)
            if (r12 < 0) goto L196
            r13 = r1
        L13d:
            r14 = r11[r13]     // Catch: java.lang.Throwable -> L1ac
            r16 = r4
            r22 = r5
            long r4 = ~r14
            r17 = 7
            long r4 = r4 << r17
            long r4 = r4 & r14
            r17 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r4 = r4 & r17
            int r4 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r4 == 0) goto L188
            int r4 = r13 - r12
            int r4 = ~r4
            int r4 = r4 >>> 31
            r5 = 8
            int r4 = 8 - r4
            r17 = r2
            r2 = r1
        L160:
            if (r2 >= r4) goto L184
            r18 = 255(0xff, double:1.26E-321)
            long r18 = r14 & r18
            r20 = 128(0x80, double:6.3E-322)
            int r18 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r18 >= 0) goto L17a
            int r18 = r13 << 3
            int r18 = r18 + r2
            r1 = r10[r18]     // Catch: java.lang.Throwable -> L1a9
            r18 = r5
            oi.l<java.lang.Object, kotlin.Unit> r5 = r8.f11934a     // Catch: java.lang.Throwable -> L1a9
            r5.invoke(r1)     // Catch: java.lang.Throwable -> L1a9
            goto L17c
        L17a:
            r18 = r5
        L17c:
            long r14 = r14 >> r18
            int r2 = r2 + 1
            r5 = r18
            r1 = 0
            goto L160
        L184:
            r1 = r5
            if (r4 != r1) goto L19c
            goto L18a
        L188:
            r17 = r2
        L18a:
            if (r13 == r12) goto L19c
            int r13 = r13 + 1
            r1 = 0
            r5 = r22
            r4 = r16
            r2 = r17
            goto L13d
        L196:
            r17 = r2
            r16 = r4
            r22 = r5
        L19c:
            r9.e()     // Catch: java.lang.Throwable -> L1a9
            int r7 = r7 + 1
            r1 = 0
            r5 = r22
            r4 = r16
            r2 = r17
            goto L12b
        L1a9:
            r0 = move-exception
        L1aa:
            r1 = 0
            goto L1bc
        L1ac:
            r0 = move-exception
            r22 = r5
            goto L1aa
        L1b0:
            r17 = r2
            r16 = r4
            r22 = r5
            r3.f11926c = r1     // Catch: java.lang.Throwable -> L1ba
            r1 = 0
            goto L1c9
        L1ba:
            r0 = move-exception
            goto L1db
        L1bc:
            r3.f11926c = r1     // Catch: java.lang.Throwable -> L1ba
            throw r0     // Catch: java.lang.Throwable -> L1ba
        L1bf:
            r0 = move-exception
            r22 = r5
            goto L1db
        L1c3:
            r17 = r2
            r16 = r4
            r22 = r5
        L1c9:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1ba
            monitor-exit(r22)
            boolean r0 = r3.b()
            if (r0 != 0) goto L1d5
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L1d5:
            r4 = r16
            r2 = r17
            goto L11b
        L1db:
            monitor-exit(r22)
            throw r0
        L1dd:
            java.lang.Object r0 = r0.f6667b
            Nj.G r0 = (Nj.G) r0
            ei.e r0 = r0.getCoroutineContext()
            float r0 = I.C1269v0.h(r0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
    }
}

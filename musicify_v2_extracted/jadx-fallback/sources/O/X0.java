package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13915c;

    public /* synthetic */ X0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f13913a = r2
            r0.f13914b = r1
            r0.f13915c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r46) {
            r45 = this;
            r0 = r45
            r1 = 2
            r2 = 0
            java.lang.String r3 = "_connection"
            r4 = 0
            r5 = 1
            java.lang.Object r6 = r0.f13915c
            java.lang.Object r7 = r0.f13914b
            int r0 = r0.f13913a
            switch(r0) {
                case 0: goto L223;
                case 1: goto L20d;
                case 2: goto La9;
                case 3: goto L89;
                case 4: goto L55;
                case 5: goto L40;
                default: goto L11;
            }
        L11:
            r0 = r46
            java.lang.String r0 = (java.lang.String) r0
            int r1 = com.apple.android.music.replayinapp.MilestoneFullScreenFragment.f48385c
            java.lang.String r1 = "platformId"
            kotlin.jvm.internal.l.g(r0, r1)
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment r7 = (com.apple.android.music.replayinapp.MilestoneFullScreenFragment) r7
            boolean r1 = r7.isAdded()
            if (r1 == 0) goto L3d
            Yb.f.dismissModalBottomSheet$default(r7, r4, r5, r4)
            androidx.lifecycle.d0 r1 = r7.f48387b
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.replayinapp.ReplayShareViewModel r1 = (com.apple.android.music.replayinapp.ReplayShareViewModel) r1
            androidx.fragment.app.t r2 = r7.requireActivity()
            java.lang.String r3 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.io.File r6 = (java.io.File) r6
            r1.shareAssetToPlatform(r6, r0, r2)
        L3d:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L40:
            r0 = r46
            o5.a r0 = (p295o5.a) r0
            kotlin.jvm.internal.l.g(r0, r3)
            p9.h r7 = (p319p9.h) r7
            p9.h$a r1 = r7.f68190b
            java.util.List r6 = (java.util.List) r6
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r1.insert(r0, r6)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L55:
            r0 = r46
            O1.h r0 = (O1.h) r0
            long r1 = r0.f14399a
            float r1 = O1.h.c(r1)
            O1.c r7 = (O1.c) r7
            int r1 = r7.x0(r1)
            long r2 = r0.f14399a
            float r0 = O1.h.b(r2)
            int r0 = r7.x0(r0)
            long r1 = (long) r1
            r3 = 32
            long r1 = r1 << r3
            long r3 = (long) r0
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r7
            long r0 = r1 | r3
            O1.l r2 = new O1.l
            r2.<init>(r0)
            z0.t0 r6 = (p506z0.InterfaceC7000t0) r6
            r6.setValue(r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L89:
            r0 = r46
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$e r0 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.e) r0
            if (r0 == 0) goto La4
            boolean r1 = r0.f47130h
            if (r1 != r5) goto La4
            com.apple.android.music.player.A$a r6 = (com.apple.android.music.player.A.a) r6
            int r1 = r6.c()
            com.apple.android.music.player.A r7 = (com.apple.android.music.player.A) r7
            int r1 = r7.F(r1, r5)
            int r0 = r0.f47123a
            if (r0 != r1) goto La4
            r2 = r5
        La4:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        La9:
            java.lang.String r7 = (java.lang.String) r7
            U5.S r6 = (U5.S) r6
            r0 = r46
            o5.a r0 = (p295o5.a) r0
            java.lang.String r4 = "getValue(...)"
            kotlin.jvm.internal.l.g(r0, r3)
            java.lang.String r3 = "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)"
            o5.c r3 = r0.J0(r3)
            r3.J(r5, r7)     // Catch: java.lang.Throwable -> Le2
            F.a r7 = new F.a     // Catch: java.lang.Throwable -> Le2
            r7.<init>()     // Catch: java.lang.Throwable -> Le2
            F.a r8 = new F.a     // Catch: java.lang.Throwable -> Le2
            r8.<init>()     // Catch: java.lang.Throwable -> Le2
        Lc9:
            boolean r9 = r3.H0()     // Catch: java.lang.Throwable -> Le2
            if (r9 == 0) goto Lf8
            java.lang.String r9 = r3.y0(r2)     // Catch: java.lang.Throwable -> Le2
            boolean r10 = r7.containsKey(r9)     // Catch: java.lang.Throwable -> Le2
            if (r10 != 0) goto Le5
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Le2
            r10.<init>()     // Catch: java.lang.Throwable -> Le2
            r7.put(r9, r10)     // Catch: java.lang.Throwable -> Le2
            goto Le5
        Le2:
            r0 = move-exception
            goto L209
        Le5:
            java.lang.String r9 = r3.y0(r2)     // Catch: java.lang.Throwable -> Le2
            boolean r10 = r8.containsKey(r9)     // Catch: java.lang.Throwable -> Le2
            if (r10 != 0) goto Lc9
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Le2
            r10.<init>()     // Catch: java.lang.Throwable -> Le2
            r8.put(r9, r10)     // Catch: java.lang.Throwable -> Le2
            goto Lc9
        Lf8:
            r3.reset()     // Catch: java.lang.Throwable -> Le2
            r6.D(r0, r7)     // Catch: java.lang.Throwable -> Le2
            r6.C(r0, r8)     // Catch: java.lang.Throwable -> Le2
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Le2
            r0.<init>()     // Catch: java.lang.Throwable -> Le2
        L106:
            boolean r6 = r3.H0()     // Catch: java.lang.Throwable -> Le2
            if (r6 == 0) goto L205
            java.lang.String r10 = r3.y0(r2)     // Catch: java.lang.Throwable -> Le2
            long r11 = r3.n0(r5)     // Catch: java.lang.Throwable -> Le2
            int r6 = (int) r11     // Catch: java.lang.Throwable -> Le2
            M5.C$b r11 = U5.X.f(r6)     // Catch: java.lang.Throwable -> Le2
            byte[] r6 = r3.i0(r1)     // Catch: java.lang.Throwable -> Le2
            androidx.work.b r9 = androidx.work.b.f34062b     // Catch: java.lang.Throwable -> Le2
            androidx.work.b r12 = androidx.work.b.C0407b.a(r6)     // Catch: java.lang.Throwable -> Le2
            r6 = 3
            long r13 = r3.n0(r6)     // Catch: java.lang.Throwable -> Le2
            int r6 = (int) r13     // Catch: java.lang.Throwable -> Le2
            r9 = 4
            long r13 = r3.n0(r9)     // Catch: java.lang.Throwable -> Le2
            int r9 = (int) r13     // Catch: java.lang.Throwable -> Le2
            r13 = 14
            long r13 = r3.n0(r13)     // Catch: java.lang.Throwable -> Le2
            r15 = 15
            long r15 = r3.n0(r15)     // Catch: java.lang.Throwable -> Le2
            r1 = 16
            long r17 = r3.n0(r1)     // Catch: java.lang.Throwable -> Le2
            r1 = 17
            r20 = r6
            long r5 = r3.n0(r1)     // Catch: java.lang.Throwable -> Le2
            int r1 = (int) r5     // Catch: java.lang.Throwable -> Le2
            M5.a r21 = U5.X.c(r1)     // Catch: java.lang.Throwable -> Le2
            r1 = 18
            long r22 = r3.n0(r1)     // Catch: java.lang.Throwable -> Le2
            r1 = 19
            long r24 = r3.n0(r1)     // Catch: java.lang.Throwable -> Le2
            r1 = 20
            long r5 = r3.n0(r1)     // Catch: java.lang.Throwable -> Le2
            int r1 = (int) r5     // Catch: java.lang.Throwable -> Le2
            r5 = 21
            long r28 = r3.n0(r5)     // Catch: java.lang.Throwable -> Le2
            r5 = 22
            long r5 = r3.n0(r5)     // Catch: java.lang.Throwable -> Le2
            int r5 = (int) r5     // Catch: java.lang.Throwable -> Le2
            r6 = 5
            r30 = r5
            long r5 = r3.n0(r6)     // Catch: java.lang.Throwable -> Le2
            int r5 = (int) r5     // Catch: java.lang.Throwable -> Le2
            M5.s r35 = U5.X.d(r5)     // Catch: java.lang.Throwable -> Le2
            r5 = 6
            byte[] r5 = r3.i0(r5)     // Catch: java.lang.Throwable -> Le2
            androidx.work.impl.utils.h r34 = U5.X.j(r5)     // Catch: java.lang.Throwable -> Le2
            r5 = 7
            long r5 = r3.n0(r5)     // Catch: java.lang.Throwable -> Le2
            int r5 = (int) r5     // Catch: java.lang.Throwable -> Le2
            if (r5 == 0) goto L18e
            r36 = 1
            goto L190
        L18e:
            r36 = r2
        L190:
            r5 = 8
            long r5 = r3.n0(r5)     // Catch: java.lang.Throwable -> Le2
            int r5 = (int) r5     // Catch: java.lang.Throwable -> Le2
            if (r5 == 0) goto L19c
            r37 = 1
            goto L19e
        L19c:
            r37 = r2
        L19e:
            r5 = 9
            long r5 = r3.n0(r5)     // Catch: java.lang.Throwable -> Le2
            int r5 = (int) r5     // Catch: java.lang.Throwable -> Le2
            if (r5 == 0) goto L1aa
            r38 = 1
            goto L1ac
        L1aa:
            r38 = r2
        L1ac:
            r5 = 10
            long r5 = r3.n0(r5)     // Catch: java.lang.Throwable -> Le2
            int r5 = (int) r5     // Catch: java.lang.Throwable -> Le2
            if (r5 == 0) goto L1b8
            r39 = 1
            goto L1ba
        L1b8:
            r39 = r2
        L1ba:
            r5 = 11
            long r40 = r3.n0(r5)     // Catch: java.lang.Throwable -> Le2
            r5 = 12
            long r42 = r3.n0(r5)     // Catch: java.lang.Throwable -> Le2
            r5 = 13
            byte[] r5 = r3.i0(r5)     // Catch: java.lang.Throwable -> Le2
            java.util.LinkedHashSet r44 = U5.X.a(r5)     // Catch: java.lang.Throwable -> Le2
            M5.e r33 = new M5.e     // Catch: java.lang.Throwable -> Le2
            r33.<init>(r34, r35, r36, r37, r38, r39, r40, r42, r44)     // Catch: java.lang.Throwable -> Le2
            java.lang.String r5 = r3.y0(r2)     // Catch: java.lang.Throwable -> Le2
            java.lang.Object r5 = p042bi.H.q(r5, r7)     // Catch: java.lang.Throwable -> Le2
            kotlin.jvm.internal.l.f(r5, r4)     // Catch: java.lang.Throwable -> Le2
            r31 = r5
            java.util.List r31 = (java.util.List) r31     // Catch: java.lang.Throwable -> Le2
            java.lang.String r5 = r3.y0(r2)     // Catch: java.lang.Throwable -> Le2
            java.lang.Object r5 = p042bi.H.q(r5, r8)     // Catch: java.lang.Throwable -> Le2
            kotlin.jvm.internal.l.f(r5, r4)     // Catch: java.lang.Throwable -> Le2
            r32 = r5
            java.util.List r32 = (java.util.List) r32     // Catch: java.lang.Throwable -> Le2
            r27 = r9
            U5.z$c r9 = new U5.z$c     // Catch: java.lang.Throwable -> Le2
            r26 = r1
            r19 = r33
            r9.<init>(r10, r11, r12, r13, r15, r17, r19, r20, r21, r22, r24, r26, r27, r28, r30, r31, r32)     // Catch: java.lang.Throwable -> Le2
            r0.add(r9)     // Catch: java.lang.Throwable -> Le2
            r1 = 2
            r5 = 1
            goto L106
        L205:
            r3.close()
            return r0
        L209:
            r3.close()
            throw r0
        L20d:
            r0 = r46
            android.view.TextureView r0 = (android.view.TextureView) r0
            java.lang.String r1 = "it"
            kotlin.jvm.internal.l.g(r0, r1)
            oi.l r7 = (p308oi.l) r7
            r7.invoke(r4)
            Rb.q r6 = (Rb.q) r6
            r6.f()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L223:
            r0 = r46
            O.F$b r0 = (O.F.b) r0
            boolean r1 = r0.f13741b
            if (r1 == 0) goto L22e
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L230
        L22e:
            r1 = 1065353216(0x3f800000, float:1.0)
        L230:
            O.m1 r6 = (O.m1) r6
            O.D0 r2 = r6.f14093d
            O.D0 r3 = O.D0.Horizontal
            long r4 = r0.f13740a
            r0 = 0
            if (r2 != r3) goto L241
            r2 = 1
            long r3 = U0.c.a(r4, r0, r2)
            goto L247
        L241:
            r2 = 1
            r3 = 2
            long r3 = U0.c.a(r4, r0, r3)
        L247:
            long r0 = U0.c.g(r3, r1)
            O.B0 r7 = (O.B0) r7
            r7.b(r2, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}

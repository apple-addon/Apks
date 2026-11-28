package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class W implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2281b;

    public /* synthetic */ W(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2280a = r2
            r0.f2281b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r14) {
            r13 = this;
            r0 = 0
            java.lang.Object r1 = r13.f2281b
            int r13 = r13.f2280a
            switch(r13) {
                case 0: goto L130;
                case 1: goto L123;
                case 2: goto Lf3;
                case 3: goto Le0;
                case 4: goto L9b;
                case 5: goto L89;
                case 6: goto L2a;
                case 7: goto L21;
                case 8: goto L17;
                default: goto L8;
            }
        L8:
            z0.u0 r14 = (p506z0.C7002u0) r14
            z0.p0 r13 = r14.f86186b
            z0.p0 r1 = (p506z0.C6993p0) r1
            boolean r13 = kotlin.jvm.internal.l.c(r13, r1)
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)
            return r13
        L17:
            z0.S r14 = (p506z0.S) r14
            x0.C r13 = new x0.C
            w0.i6 r1 = (p446w0.i6) r1
            r13.<init>(r1)
            return r13
        L21:
            com.apple.android.music.replayinapp.ReplayRoomFragment r1 = (com.apple.android.music.replayinapp.ReplayRoomFragment) r1
            java.io.File r14 = (java.io.File) r14
            kotlin.Unit r13 = com.apple.android.music.replayinapp.ReplayRoomFragment.G1(r1, r14)
            return r13
        L2a:
            java.lang.String r1 = (java.lang.String) r1
            o5.a r14 = (p295o5.a) r14
            java.lang.String r13 = "_connection"
            kotlin.jvm.internal.l.g(r14, r13)
            java.lang.String r13 = "SELECT * FROM cachedaudioanalysis WHERE id IN (?)"
            o5.c r13 = r14.J0(r13)
            r14 = 1
            r13.J(r14, r1)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r14 = "id"
            int r14 = Bi.e.f(r13, r14)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r1 = "json_value"
            int r1 = Bi.e.f(r13, r1)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r2 = "source"
            int r2 = Bi.e.f(r13, r2)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r3 = "timestamp"
            int r3 = Bi.e.f(r13, r3)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r4 = "hasFades"
            int r4 = Bi.e.f(r13, r4)     // Catch: java.lang.Throwable -> L7e
            boolean r5 = r13.H0()     // Catch: java.lang.Throwable -> L7e
            if (r5 == 0) goto L81
            java.lang.String r7 = r13.y0(r14)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r8 = r13.y0(r1)     // Catch: java.lang.Throwable -> L7e
            long r0 = r13.n0(r2)     // Catch: java.lang.Throwable -> L7e
            int r9 = (int) r0     // Catch: java.lang.Throwable -> L7e
            long r10 = r13.n0(r3)     // Catch: java.lang.Throwable -> L7e
            long r0 = r13.n0(r4)     // Catch: java.lang.Throwable -> L7e
            int r12 = (int) r0     // Catch: java.lang.Throwable -> L7e
            o9.f r6 = new o9.f     // Catch: java.lang.Throwable -> L7e
            r6.<init>(r7, r8, r9, r10, r12)     // Catch: java.lang.Throwable -> L7e
            r0 = r6
            goto L81
        L7e:
            r0 = move-exception
            r14 = r0
            goto L85
        L81:
            r13.close()
            return r0
        L85:
            r13.close()
            throw r14
        L89:
            d0.a r14 = (p068d0.a) r14
            h0.c r1 = (p153h0.c) r1
            oi.p<? super d0.a, ? super android.content.Context, kotlin.Unit> r13 = r1.f58977Q
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = p291o1.C5567i.a(r1, r0)
            r13.invoke(r14, r0)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L9b:
            gk.e r14 = (gk.e) r14
            java.lang.String r13 = "$this$putJsonArray"
            kotlin.jvm.internal.l.g(r14, r13)
            com.apple.android.music.model.AccountNotificationsStateResponse r1 = (com.apple.android.music.model.AccountNotificationsStateResponse) r1
            java.util.List r13 = r1.getPushNotificationSettings()
            if (r13 == 0) goto Ldd
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
        Lb0:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto Ldd
            java.lang.Object r0 = r13.next()
            com.apple.android.music.model.PushNotificationSetting r0 = (com.apple.android.music.model.PushNotificationSetting) r0
            gk.z r1 = new gk.z
            r1.<init>()
            java.lang.String r2 = r0.getName()
            java.lang.String r3 = "name"
            E1.M.q(r1, r3, r2)
            java.lang.String r2 = "isEnabled"
            java.lang.Boolean r0 = r0.getIsEnabled()
            E1.M.p(r1, r2, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            gk.y r0 = r1.a()
            r14.a(r0)
            goto Lb0
        Ldd:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        Le0:
            java.lang.Integer r14 = (java.lang.Integer) r14
            int r13 = r14.intValue()
            com.apple.android.music.player2.m[] r1 = (com.apple.android.music.player2.EnumC3996m[]) r1
            r13 = r1[r13]
            int r13 = r13.getId()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            return r13
        Lf3:
            java.lang.Throwable r14 = (java.lang.Throwable) r14
            com.apple.android.music.library3.LibraryComposeContentFragment r1 = (com.apple.android.music.library3.LibraryComposeContentFragment) r1
            r1.f44397x = r0
            if (r14 != 0) goto L11d
            androidx.lifecycle.H r13 = r1.getViewLifecycleOwnerLiveData()
            java.lang.Object r13 = r13.getValue()
            androidx.lifecycle.C r13 = (androidx.lifecycle.C) r13
            if (r13 != 0) goto L10a
            kotlin.Unit r13 = kotlin.Unit.f62964a
            goto L122
        L10a:
            androidx.lifecycle.x r14 = E.a.g(r13)
            com.apple.android.music.library3.z r2 = new com.apple.android.music.library3.z
            r2.<init>(r1, r13)
            com.apple.android.music.library3.y r13 = new com.apple.android.music.library3.y
            r13.<init>(r1, r0)
            r1 = 2
            Nj.C1699g.c(r14, r2, r0, r13, r1)
            goto L120
        L11d:
            r14.toString()
        L120:
            kotlin.Unit r13 = kotlin.Unit.f62964a
        L122:
            return r13
        L123:
            java.util.List r14 = (java.util.List) r14
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r13 = r14.retainAll(r1)
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)
            return r13
        L130:
            V0.M r14 = (V0.M) r14
            java.lang.String r13 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r14, r13)
            Ck.c0 r1 = (Ck.c0) r1
            I.c<U0.c, I.p> r13 = r1.f2236t
            java.lang.Object r13 = r13.d()
            U0.c r13 = (U0.c) r13
            long r2 = r13.f21743a
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r13 = (int) r2
            float r13 = java.lang.Float.intBitsToFloat(r13)
            r14.F(r13)
            I.c<U0.c, I.p> r13 = r1.f2236t
            java.lang.Object r13 = r13.d()
            U0.c r13 = (U0.c) r13
            long r0 = r13.f21743a
            r13 = 32
            long r0 = r0 >> r13
            int r13 = (int) r0
            float r13 = java.lang.Float.intBitsToFloat(r13)
            r14.L1(r13)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}

package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class E implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19208a;

    public /* synthetic */ E(int r1) {
            r0 = this;
            r0.f19208a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ E(com.apple.android.music.AppleMusicApplication r1) {
            r0 = this;
            r1 = 1
            r0.f19208a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            r0 = 3
            r1 = 2
            r2 = 0
            r3 = 4
            int r8 = r8.f19208a
            switch(r8) {
                case 0: goto L27c;
                case 1: goto L1d0;
                case 2: goto L1bd;
                case 3: goto L1b6;
                case 4: goto L1a8;
                case 5: goto L1a1;
                case 6: goto L17e;
                case 7: goto L15d;
                case 8: goto L158;
                default: goto L9;
            }
        L9:
            java.lang.String r8 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"
            kotlin.jvm.internal.l.e(r9, r8)
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r8 = r9.get(r2)
            r2 = 0
            if (r8 == 0) goto L1a
            z1.h r8 = (p507z1.EnumC7020h) r8
            goto L1b
        L1a:
            r8 = r2
        L1b:
            kotlin.jvm.internal.l.d(r8)
            java.lang.Object r1 = r9.get(r1)
            if (r1 == 0) goto L27
            java.lang.Integer r1 = (java.lang.Integer) r1
            goto L28
        L27:
            r1 = r2
        L28:
            kotlin.jvm.internal.l.d(r1)
            int r1 = r1.intValue()
            java.lang.Object r0 = r9.get(r0)
            if (r0 == 0) goto L38
            java.lang.Integer r0 = (java.lang.Integer) r0
            goto L39
        L38:
            r0 = r2
        L39:
            kotlin.jvm.internal.l.d(r0)
            int r0 = r0.intValue()
            java.lang.Object r3 = r9.get(r3)
            if (r3 == 0) goto L49
            java.lang.String r3 = (java.lang.String) r3
            goto L4a
        L49:
            r3 = r2
        L4a:
            kotlin.jvm.internal.l.d(r3)
            int[] r4 = z1.H.c.f86273a
            int r8 = r8.ordinal()
            r8 = r4[r8]
            r4 = 1
            switch(r8) {
                case 1: goto L133;
                case 2: goto L10e;
                case 3: goto Le9;
                case 4: goto Lc3;
                case 5: goto L9d;
                case 6: goto L77;
                case 7: goto L5f;
                default: goto L59;
            }
        L59:
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
        L5f:
            java.lang.Object r8 = r9.get(r4)
            if (r8 == 0) goto L68
            r2 = r8
            java.lang.String r2 = (java.lang.String) r2
        L68:
            kotlin.jvm.internal.l.d(r2)
            z1.c$d r8 = new z1.c$d
            z1.N r9 = new z1.N
            r9.<init>(r2)
            r8.<init>(r9, r1, r0, r3)
            goto L157
        L77:
            java.lang.Object r8 = r9.get(r4)
            L0.u r9 = p507z1.H.f86253g
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r4 = kotlin.jvm.internal.l.c(r8, r4)
            if (r4 == 0) goto L86
            goto L93
        L86:
            if (r8 == 0) goto L93
            java.lang.Object r9 = r9.f11357b
            oi.l r9 = (p308oi.l) r9
            java.lang.Object r8 = r9.invoke(r8)
            r2 = r8
            z1.o$a r2 = (p507z1.AbstractC7027o.a) r2
        L93:
            kotlin.jvm.internal.l.d(r2)
            z1.c$d r8 = new z1.c$d
            r8.<init>(r2, r1, r0, r3)
            goto L157
        L9d:
            java.lang.Object r8 = r9.get(r4)
            L0.u r9 = p507z1.H.f86252f
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r4 = kotlin.jvm.internal.l.c(r8, r4)
            if (r4 == 0) goto Lac
            goto Lb9
        Lac:
            if (r8 == 0) goto Lb9
            java.lang.Object r9 = r9.f11357b
            oi.l r9 = (p308oi.l) r9
            java.lang.Object r8 = r9.invoke(r8)
            r2 = r8
            z1.o$b r2 = (p507z1.AbstractC7027o.b) r2
        Lb9:
            kotlin.jvm.internal.l.d(r2)
            z1.c$d r8 = new z1.c$d
            r8.<init>(r2, r1, r0, r3)
            goto L157
        Lc3:
            java.lang.Object r8 = r9.get(r4)
            L0.u r9 = p507z1.H.f86251e
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r4 = kotlin.jvm.internal.l.c(r8, r4)
            if (r4 == 0) goto Ld2
            goto Ldf
        Ld2:
            if (r8 == 0) goto Ldf
            java.lang.Object r9 = r9.f11357b
            oi.l r9 = (p308oi.l) r9
            java.lang.Object r8 = r9.invoke(r8)
            r2 = r8
            z1.a0 r2 = (p507z1.a0) r2
        Ldf:
            kotlin.jvm.internal.l.d(r2)
            z1.c$d r8 = new z1.c$d
            r8.<init>(r2, r1, r0, r3)
            goto L157
        Le9:
            java.lang.Object r8 = r9.get(r4)
            L0.u r9 = p507z1.H.f86250d
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r4 = kotlin.jvm.internal.l.c(r8, r4)
            if (r4 == 0) goto Lf8
            goto L105
        Lf8:
            if (r8 == 0) goto L105
            java.lang.Object r9 = r9.f11357b
            oi.l r9 = (p308oi.l) r9
            java.lang.Object r8 = r9.invoke(r8)
            r2 = r8
            z1.b0 r2 = (p507z1.b0) r2
        L105:
            kotlin.jvm.internal.l.d(r2)
            z1.c$d r8 = new z1.c$d
            r8.<init>(r2, r1, r0, r3)
            goto L157
        L10e:
            java.lang.Object r8 = r9.get(r4)
            L0.u r9 = p507z1.H.f86255i
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r4 = kotlin.jvm.internal.l.c(r8, r4)
            if (r4 == 0) goto L11d
            goto L12a
        L11d:
            if (r8 == 0) goto L12a
            java.lang.Object r9 = r9.f11357b
            oi.l r9 = (p308oi.l) r9
            java.lang.Object r8 = r9.invoke(r8)
            r2 = r8
            z1.L r2 = (p507z1.L) r2
        L12a:
            kotlin.jvm.internal.l.d(r2)
            z1.c$d r8 = new z1.c$d
            r8.<init>(r2, r1, r0, r3)
            goto L157
        L133:
            java.lang.Object r8 = r9.get(r4)
            L0.u r9 = p507z1.H.f86254h
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r4 = kotlin.jvm.internal.l.c(r8, r4)
            if (r4 == 0) goto L142
            goto L14f
        L142:
            if (r8 == 0) goto L14f
            java.lang.Object r9 = r9.f11357b
            oi.l r9 = (p308oi.l) r9
            java.lang.Object r8 = r9.invoke(r8)
            r2 = r8
            z1.y r2 = (p507z1.C7036y) r2
        L14f:
            kotlin.jvm.internal.l.d(r2)
            z1.c$d r8 = new z1.c$d
            r8.<init>(r2, r1, r0, r3)
        L157:
            return r8
        L158:
            z1.Q r9 = (p507z1.Q) r9
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L15d:
            w1.L r9 = (p447w1.L) r9
            w1.n r8 = new w1.n
            N0.l r0 = new N0.l
            r0.<init>(r3)
            N0.l r1 = new N0.l
            r1.<init>(r3)
            r8.<init>(r0, r1)
            vi.l<java.lang.Object>[] r0 = p447w1.H.f80111a
            w1.K<w1.n> r0 = p447w1.D.f80086v
            vi.l<java.lang.Object>[] r1 = p447w1.H.f80111a
            r2 = 13
            r1 = r1[r2]
            r9.d(r0, r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L17e:
            I.X$b r9 = (I.X.b) r9
            r8 = 1332(0x534, float:1.867E-42)
            r9.f6689a = r8
            r8 = 0
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            r0 = 666(0x29a, float:9.33E-43)
            I.X$a r8 = r9.b(r0, r8)
            I.w r0 = p331q0.C5776o0.f69252b
            r8.f500b = r0
            r8 = 1133576192(0x43910000, float:290.0)
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            int r0 = r9.f6689a
            r9.b(r0, r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L1a1:
            com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction r9 = (com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction) r9
            com.apple.mediaservices.amskit.webcontainers.RunnableIWebAction r8 = com.apple.mediaservices.amskit.webcontainers.WebActionRegistry.a(r9)
            return r8
        L1a8:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r8 = r9.booleanValue()
            int r9 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.medialibrary.javanative.medialibrary.proxy.SVProxyLogger.SVProxyLoggerNative.setLoggerEnabled(r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L1b6:
            gk.g r9 = (gk.g) r9
            kotlin.Unit r8 = com.apple.android.music.model.notifications.NotificationSerializer.a(r9)
            return r8
        L1bd:
            com.apple.android.music.common.y r9 = (com.apple.android.music.common.C3569y) r9
            java.lang.String r8 = "it"
            kotlin.jvm.internal.l.g(r9, r8)
            com.apple.android.music.common.z r8 = r9.f42696a
            if (r8 == 0) goto L1cd
            java.lang.String r8 = r8.p()
            goto L1cf
        L1cd:
            java.lang.String r8 = "null"
        L1cf:
            return r8
        L1d0:
            Kf.g r9 = (Kf.g) r9
            com.apple.android.music.AppleMusicApplication r8 = com.apple.android.music.AppleMusicApplication.f37873Q
            if (r9 != 0) goto L1da
            kotlin.Unit r8 = kotlin.Unit.f62964a
            goto L27b
        L1da:
            java.lang.String r8 = r9.d()
            java.lang.Integer r3 = r9.f()
            if (r3 == 0) goto L1e9
            int r3 = r3.intValue()
            goto L1ea
        L1e9:
            r3 = r2
        L1ea:
            java.lang.Integer r4 = r9.a()
            ja.b r5 = p202ja.C5105b.f60694a
            r5.getClass()
            ja.E0 r5 = p202ja.C5105b.a()
            r6 = -1
            if (r4 == 0) goto L1ff
            int r4 = r4.intValue()
            goto L200
        L1ff:
            r4 = r6
        L200:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            O2.e$a<java.lang.Integer> r7 = p202ja.C5105b.f60695b
            r5.h(r7, r4)
            java.lang.Integer r4 = r9.c()
            ja.E0 r5 = p202ja.C5105b.a()
            if (r4 == 0) goto L217
            int r6 = r4.intValue()
        L217:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
            O2.e$a<java.lang.Integer> r6 = p202ja.C5105b.f60696c
            r5.h(r6, r4)
            java.lang.Integer r9 = r9.b()
            ja.E0 r4 = p202ja.C5105b.a()
            if (r9 == 0) goto L22e
            int r2 = r9.intValue()
        L22e:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
            O2.e$a<java.lang.Integer> r2 = p202ja.C5105b.f60701h
            r4.h(r2, r9)
            ja.E0 r9 = p202ja.C5105b.a()
            if (r8 != 0) goto L240
            java.lang.String r2 = ""
            goto L241
        L240:
            r2 = r8
        L241:
            O2.e$a<java.lang.String> r4 = p202ja.C5105b.f60697d
            r9.h(r4, r2)
            ja.E0 r9 = p202ja.C5105b.a()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            O2.e$a<java.lang.Integer> r4 = p202ja.C5105b.f60700g
            r9.h(r4, r2)
            if (r3 == r1) goto L258
            if (r3 == r0) goto L258
            goto L279
        L258:
            com.apple.android.mediaservices.javanative.utils.SVErrorReporter$SVErrorReporterPtr r9 = com.apple.android.music.AppleMusicApplication.a.b()
            com.apple.android.mediaservices.javanative.utils.SVErrorReporter$SVErrorReporterNative r9 = r9.get()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Google Play Age Signals significant change status: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r1 = " installId "
            r0.append(r1)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r9.logError(r8)
        L279:
            kotlin.Unit r8 = kotlin.Unit.f62964a
        L27b:
            return r8
        L27c:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r8 = r9.booleanValue()
            kotlin.Unit r8 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.B(r8)
            return r8
    }
}

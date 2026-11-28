package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6601b;

    public /* synthetic */ E0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6600a = r2
            r0.f6601b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r23) {
            r22 = this;
            r0 = r22
            r1 = 1
            r2 = 0
            r3 = 0
            java.lang.Object r4 = r0.f6601b
            int r0 = r0.f6600a
            switch(r0) {
                case 0: goto L1ce;
                case 1: goto L1bd;
                case 2: goto L176;
                case 3: goto L157;
                case 4: goto L149;
                case 5: goto L136;
                case 6: goto Lf7;
                case 7: goto Le8;
                case 8: goto Ld3;
                case 9: goto L74;
                case 10: goto L5e;
                case 11: goto L21;
                default: goto Lc;
            }
        Lc:
            r0 = r23
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            com.apple.android.music.common.views.b0 r1 = new com.apple.android.music.common.views.b0
            r1.<init>(r0)
            com.apple.android.music.replayinapp.ReplayInAppFragment r4 = (com.apple.android.music.replayinapp.ReplayInAppFragment) r4
            r4.onOptionsItemSelected(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L21:
            r0 = r23
            z1.c$d r0 = (p507z1.C7015c.d) r0
            T r1 = r0.f86357a
            z1.c$a r1 = (p507z1.C7015c.a) r1
            boolean r2 = r1 instanceof p507z1.AbstractC7027o.b
            r5 = 14
            z1.S r4 = (p507z1.S) r4
            if (r2 == 0) goto L46
            r2 = r1
            z1.o$b r2 = (p507z1.AbstractC7027o.b) r2
            z1.S r6 = r2.f86388b
            if (r6 != 0) goto L46
            z1.o$b r1 = new z1.o$b
            java.lang.String r6 = r2.f86387a
            z1.p r2 = r2.f86389c
            r1.<init>(r6, r4, r2)
            z1.c$d r0 = p507z1.C7015c.d.a(r0, r1, r3, r3, r5)
            goto L5d
        L46:
            boolean r2 = r1 instanceof p507z1.AbstractC7027o.a
            if (r2 == 0) goto L5d
            z1.o$a r1 = (p507z1.AbstractC7027o.a) r1
            z1.S r2 = r1.f86385b
            if (r2 != 0) goto L5d
            z1.o$a r2 = new z1.o$a
            java.lang.String r6 = r1.f86384a
            z1.p r1 = r1.f86386c
            r2.<init>(r6, r4, r1)
            z1.c$d r0 = p507z1.C7015c.d.a(r0, r2, r3, r3, r5)
        L5d:
            return r0
        L5e:
            r0 = r23
            w1.L r0 = (p447w1.L) r0
            vi.l<java.lang.Object>[] r1 = p447w1.H.f80111a
            w1.K<java.util.List<w1.g>> r1 = p447w1.C6561p.f80174x
            vi.l<java.lang.Object>[] r2 = p447w1.H.f80111a
            r3 = 29
            r2 = r2[r3]
            java.util.List r4 = (java.util.List) r4
            r0.d(r1, r4)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L74:
            r0 = r23
            java.util.List r0 = (java.util.List) r0
            o0.o r4 = (p290o0.o) r4
            o0.e r5 = r4.s2()
            z1.Q r5 = r5.f66335n
            if (r5 == 0) goto Lca
            z1.P r6 = new z1.P
            z1.P r2 = r5.f86313a
            z1.X r7 = r4.f66400M
            V0.C r4 = r4.f66410b0
            if (r4 == 0) goto L91
            long r8 = r4.a()
            goto L93
        L91:
            long r8 = V0.C2558y.f23311i
        L93:
            r18 = 0
            r19 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r21 = 16777214(0xfffffe, float:2.3509884E-38)
            z1.X r8 = p507z1.X.e(r7, r8, r10, r12, r13, r14, r15, r17, r18, r19, r21)
            O1.c r13 = r2.f86309g
            O1.n r14 = r2.f86310h
            z1.c r7 = r2.f86303a
            java.util.List<z1.c$d<z1.A>> r9 = r2.f86305c
            int r10 = r2.f86306d
            boolean r11 = r2.f86307e
            int r12 = r2.f86308f
            D1.f$a r15 = r2.f86311i
            long r3 = r2.f86312j
            r16 = r3
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            z1.Q r2 = new z1.Q
            z1.s r3 = r5.f86314b
            long r4 = r5.f86315c
            r2.<init>(r6, r3, r4)
            r0.add(r2)
        Lca:
            if (r2 == 0) goto Lcd
            goto Lce
        Lcd:
            r1 = 0
        Lce:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        Ld3:
            r0 = r23
            O1.l r0 = (O1.l) r0
            long r0 = r0.f14406a
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            z0.r0 r4 = (p506z0.InterfaceC6996r0) r4
            r4.f(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Le8:
            com.apple.android.music.storeapi.model.Account r4 = (com.apple.android.music.storeapi.model.Account) r4
            r0 = r23
            com.apple.android.music.storeapi.model.Account r0 = (com.apple.android.music.storeapi.model.Account) r0
            boolean r0 = com.apple.android.music.storeapi.stores.AccountStore.a(r4, r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        Lf7:
            r0 = r23
            java.util.List r0 = (java.util.List) r0
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r4 = (com.apple.android.music.player.fragment.NewPlayerQueueViewFragment) r4
            com.apple.android.music.player.b r3 = r4.f46502u0
            java.lang.String r5 = "itemTouchHelper"
            if (r3 == 0) goto L132
            com.apple.android.music.player.z0 r3 = r3.f46336C
            if (r3 == 0) goto L11e
            java.lang.String r6 = "null cannot be cast to non-null type com.apple.android.music.player.NewUpNextTouchCallback"
            kotlin.jvm.internal.l.e(r3, r6)
            boolean r3 = r3.l
            if (r3 != 0) goto L11e
            ea.a r1 = r4.f46501t0
            if (r1 == 0) goto L118
            r1.x(r0)
            goto L12b
        L118:
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.l.m(r0)
            throw r2
        L11e:
            com.apple.android.music.player.b r0 = r4.f46502u0
            if (r0 == 0) goto L12e
            com.apple.android.music.player.z0 r0 = r0.f46336C
            if (r0 == 0) goto L127
            r2 = r0
        L127:
            if (r2 == 0) goto L12b
            r2.f47174H = r1
        L12b:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L12e:
            kotlin.jvm.internal.l.m(r5)
            throw r2
        L132:
            kotlin.jvm.internal.l.m(r5)
            throw r2
        L136:
            r0 = r23
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            int r1 = com.apple.android.music.library.fragments.LibraryPinsFragment.f43875Q
            java.lang.String r1 = "itemToRemove"
            kotlin.jvm.internal.l.g(r0, r1)
            com.apple.android.music.library.fragments.LibraryPinsFragment r4 = (com.apple.android.music.library.fragments.LibraryPinsFragment) r4
            r4.A1(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L149:
            r0 = r23
            android.view.View r0 = (android.view.View) r0
            com.apple.android.music.common.views.CustomTextView$c r0 = com.apple.android.music.common.views.CustomTextView.f42238T
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            r4.i()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L157:
            r1 = r23
            X0.c r1 = (X0.c) r1
            java.lang.String r0 = "$this$drawWithContent"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.Z1()
            r9 = 0
            r10 = 6
            r2 = r4
            V0.v r2 = (V0.AbstractC2555v) r2
            r3 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r11 = 62
            X0.e.J1(r1, r2, r3, r5, r7, r8, r9, r10, r11)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L176:
            r0 = r23
            dk.a r0 = (p088dk.a) r0
            java.lang.String r1 = "$this$buildSerialDescriptor"
            kotlin.jvm.internal.l.g(r0, r1)
            fk.g0 r1 = fk.o0.f58341b
            java.lang.String r2 = "type"
            r3 = 12
            p088dk.a.b(r0, r2, r1, r3)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "kotlinx.serialization.Polymorphic<"
            r1.<init>(r2)
            bk.f r4 = (p044bk.f) r4
            vi.d<T> r2 = r4.f36347a
            java.lang.String r2 = r2.i()
            r1.append(r2)
            r2 = 62
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            dk.i$a r2 = dk.i.a.f56974a
            r5 = 0
            dk.e[] r5 = new p088dk.e[r5]
            dk.f r1 = p088dk.h.d(r1, r2, r5)
            java.lang.String r2 = "value"
            p088dk.a.b(r0, r2, r1, r3)
            java.util.List<? extends java.lang.annotation.Annotation> r1 = r4.f36348b
            java.lang.String r2 = "<set-?>"
            kotlin.jvm.internal.l.g(r1, r2)
            r0.f56941b = r1
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L1bd:
            r0 = r23
            z0.S r0 = (p506z0.S) r0
            java.lang.String r1 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r0, r1)
            Ua.I r0 = new Ua.I
            java.util.Map r4 = (java.util.Map) r4
            r0.<init>(r4)
            return r0
        L1ce:
            r0 = r23
            z0.S r0 = (p506z0.S) r0
            I.O0 r0 = new I.O0
            I.C0 r4 = (I.C0) r4
            r0.<init>(r4)
            return r0
    }
}

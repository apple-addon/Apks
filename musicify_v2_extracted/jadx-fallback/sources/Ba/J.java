package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class J implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1029b;

    public /* synthetic */ J(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f1028a = r2
            r0.f1029b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r6 = this;
            r0 = 0
            r1 = 1
            r2 = 0
            int r3 = r6.f1028a
            switch(r3) {
                case 0: goto Lf9;
                case 1: goto Lec;
                case 2: goto Ld3;
                case 3: goto Lc9;
                case 4: goto L8e;
                case 5: goto L68;
                case 6: goto L5f;
                case 7: goto L46;
                case 8: goto L31;
                case 9: goto L27;
                case 10: goto L1b;
                case 11: goto L12;
                default: goto L8;
            }
        L8:
            java.lang.Object r6 = r6.f1029b
            w0.N4 r6 = (p446w0.N4) r6
            r6.dismiss()
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        L12:
            java.lang.Object r6 = r6.f1029b
            la.a r6 = (p242la.C5319a) r6
            m7.d r6 = p242la.C5319a.e(r6)
            return r6
        L1b:
            java.lang.Object r6 = r6.f1029b
            l0.t r6 = (p233l0.C5305t) r6
            p0.p0 r6 = r6.f63374Y
            r6.d(r1)
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        L27:
            java.lang.Object r6 = r6.f1029b
            oi.a r6 = (p308oi.a) r6
            r6.invoke()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L31:
            dk.j$d r1 = dk.j.d.f56979a
            dk.e[] r0 = new p088dk.e[r0]
            Ck.v r2 = new Ck.v
            java.lang.Object r6 = r6.f1029b
            fk.Z r6 = (fk.Z) r6
            r3 = 7
            r2.<init>(r6, r3)
            java.lang.String r6 = "kotlin.Unit"
            dk.f r6 = p088dk.h.c(r6, r1, r0, r2)
            return r6
        L46:
            int r0 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
            java.lang.Object r6 = r6.f1029b
            com.apple.android.music.settings2.fragment.SettingsFragment r6 = (com.apple.android.music.settings2.fragment.SettingsFragment) r6
            O4.w r0 = E1.M.g(r6)
            O4.L r3 = r6.f49502d
            r4 = 0
            r1 = 2131364280(0x7f0a09b8, float:1.8348393E38)
            r2 = 0
            r5 = 10
            M9.p.p(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L5f:
            java.lang.Object r6 = r6.f1029b
            com.apple.android.music.radio2.RadioViewModel r6 = (com.apple.android.music.radio2.RadioViewModel) r6
            androidx.lifecycle.MutableLiveData r6 = com.apple.android.music.radio2.RadioViewModel.b(r6)
            return r6
        L68:
            java.lang.String r0 = "audio"
            java.lang.Object r6 = r6.f1029b
            com.apple.android.music.player2.FullScreenVideoActivity r6 = (com.apple.android.music.player2.FullScreenVideoActivity) r6
            java.lang.Object r0 = r6.getSystemService(r0)
            boolean r3 = r0 instanceof android.media.AudioManager
            if (r3 == 0) goto L79
            r2 = r0
            android.media.AudioManager r2 = (android.media.AudioManager) r2
        L79:
            if (r2 == 0) goto L84
            r0 = 3
            r3 = 101(0x65, float:1.42E-43)
            r2.adjustStreamVolume(r0, r3, r1)
            r6.T(r2)
        L84:
            com.apple.android.music.player2.FullScreenVideoViewModel r6 = r6.U()
            r6.resetFadePlayerControlsJob()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L8e:
            java.lang.Object r6 = r6.f1029b
            Z2.j0 r6 = (Z2.C2761j0) r6
            r6.getClass()
            Z2.j0$a r1 = Z2.C2761j0.f27778d
            monitor-enter(r1)
            K2.i<O2.e> r3 = Z2.C2761j0.f27780f     // Catch: java.lang.Throwable -> Lb1
            if (r3 != 0) goto Lc5
            android.content.Context r3 = r6.f27782a     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r4 = "GlanceAppWidgetManager"
            java.io.File r3 = Jc.a.d(r3, r4)     // Catch: java.lang.Throwable -> Lb1
            boolean r4 = r3.exists()     // Catch: java.lang.Throwable -> Lb1
            if (r4 == 0) goto Lab
            r2 = r3
        Lab:
            if (r2 == 0) goto Lb4
            r2.delete()     // Catch: java.lang.Throwable -> Lb1
            goto Lb4
        Lb1:
            r0 = move-exception
            r6 = r0
            goto Lc7
        Lb4:
            android.content.Context r6 = r6.f27782a     // Catch: java.lang.Throwable -> Lb1
            N2.c r2 = Z2.C2761j0.f27779e     // Catch: java.lang.Throwable -> Lb1
            vi.l<java.lang.Object>[] r3 = Z2.C2761j0.a.f27785a     // Catch: java.lang.Throwable -> Lb1
            r0 = r3[r0]     // Catch: java.lang.Throwable -> Lb1
            java.lang.Object r6 = r2.a(r6, r0)     // Catch: java.lang.Throwable -> Lb1
            r3 = r6
            K2.i r3 = (K2.InterfaceC1581i) r3     // Catch: java.lang.Throwable -> Lb1
            Z2.C2761j0.f27780f = r3     // Catch: java.lang.Throwable -> Lb1
        Lc5:
            monitor-exit(r1)
            return r3
        Lc7:
            monitor-exit(r1)
            throw r6
        Lc9:
            java.lang.Object r6 = r6.f1029b
            Sb.S0 r6 = (Sb.S0) r6
            r6.d()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Ld3:
            z0.J r0 = K.a1.f9577a
            java.lang.Object r6 = r6.f1029b
            K.s1 r6 = (K.s1) r6
            java.lang.Object r0 = p291o1.C5567i.a(r6, r0)
            K.Y0 r0 = (K.Y0) r0
            r6.f9796c0 = r0
            if (r0 == 0) goto Le7
            K.k r2 = r0.a()
        Le7:
            r6.f9797d0 = r2
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Lec:
            java.lang.Object r6 = r6.f1029b
            G5.g r6 = (G5.g) r6
            boolean r6 = G5.g.e(r6)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        Lf9:
            java.lang.Object r6 = r6.f1029b
            U.L r6 = (U.L) r6
            int r6 = r6.h()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            return r6
    }
}

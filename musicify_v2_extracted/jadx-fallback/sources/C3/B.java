package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1614c;

    public /* synthetic */ B(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f1612a = r2
            r0.f1613b = r1
            r0.f1614c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r42 = this;
            r0 = r42
            int r1 = r0.f1612a
            switch(r1) {
                case 0: goto L126;
                case 1: goto L23;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r0.f1614c
            q8.Oe r1 = (p338q8.Oe) r1
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70770b0
            int r2 = r2.getLineCount()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r0 = r0.f1613b
            com.apple.android.music.listennow.ListenNowEpoxyController$Q r0 = (com.apple.android.music.listennow.ListenNowEpoxyController.Q) r0
            r0.f44932a = r2
            java.lang.Integer r2 = r0.f44933b
            if (r2 == 0) goto L22
            r0.a(r1)
        L22:
            return
        L23:
            java.lang.Object r1 = r0.f1613b
            J4.G2 r1 = (J4.G2) r1
            J4.a3 r2 = r1.f8084h
            java.lang.Object r0 = r0.f1614c
            r3 = r0
            J4.n4 r3 = (J4.n4) r3
            r1.f8095t = r3
            J4.G2$d r0 = new J4.G2$d
            r0.<init>(r1, r3)
            r3.Y(r0)
            r1.f8097v = r0
            r4 = 0
            J4.a3$d r0 = r2.f8391h     // Catch: android.os.RemoteException -> L41
            r0.o(r4, r3)     // Catch: android.os.RemoteException -> L41
            goto L47
        L41:
            r0 = move-exception
            java.lang.String r5 = "Exception in using media1 API"
            C3.C1005x.e(r5, r0)
        L47:
            K4.A r0 = r2.l
            K4.A$f r0 = r0.f10471a
            android.media.session.MediaSession r0 = r0.f10479a
            r2 = 1
            r0.setActive(r2)
            J4.m4 r5 = new J4.m4
            z3.D r6 = r3.a()
            J4.u4 r8 = r3.g()
            z3.F$d r9 = r3.d()
            z3.F$d r10 = r3.d()
            z3.E r12 = r3.getPlaybackParameters()
            int r13 = r3.getRepeatMode()
            boolean r14 = r3.getShuffleModeEnabled()
            z3.W r15 = r3.O()
            z3.M r16 = r3.n0()
            r0 = 18
            boolean r0 = r3.h(r0)
            if (r0 == 0) goto L86
            z3.y r0 = r3.X()
        L83:
            r18 = r0
            goto L89
        L86:
            z3.y r0 = p509z3.y.f87122L
            goto L83
        L89:
            r0 = 22
            boolean r0 = r3.h(r0)
            if (r0 == 0) goto L98
            float r0 = r3.getVolume()
        L95:
            r19 = r0
            goto L9b
        L98:
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L95
        L9b:
            r0 = 21
            boolean r0 = r3.h(r0)
            if (r0 == 0) goto Laa
            z3.f r0 = r3.getAudioAttributes()
        La7:
            r21 = r0
            goto Lad
        Laa:
            z3.f r0 = p509z3.C7043f.f86736i
            goto La7
        Lad:
            r0 = 28
            boolean r0 = r3.h(r0)
            if (r0 == 0) goto Lbc
            B3.c r0 = r3.C()
        Lb9:
            r23 = r0
            goto Lbf
        Lbc:
            B3.c r0 = B3.c.f869d
            goto Lb9
        Lbf:
            z3.o r24 = r3.Q()
            r0 = 23
            boolean r0 = r3.h(r0)
            if (r0 == 0) goto Lcf
            int r4 = r3.J()
        Lcf:
            r25 = r4
            boolean r26 = r3.p0()
            boolean r27 = r3.getPlayWhenReady()
            int r29 = r3.getPlaybackSuppressionReason()
            int r30 = r3.getPlaybackState()
            boolean r31 = r3.isPlaying()
            boolean r32 = r3.isLoading()
            z3.y r33 = r3.o0()
            long r34 = r3.k0()
            long r36 = r3.U()
            long r38 = r3.N()
            r0 = 30
            boolean r0 = r3.h(r0)
            if (r0 == 0) goto L108
            z3.Q r0 = r3.A()
        L105:
            r40 = r0
            goto L10b
        L108:
            z3.Q r0 = p509z3.Q.f86674b
            goto L105
        L10b:
            z3.P r41 = r3.H()
            r22 = 0
            r28 = 1
            r7 = 0
            r11 = 0
            r17 = 0
            r20 = 1065353216(0x3f800000, float:1.0)
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r36, r38, r40, r41)
            r1.f8094s = r5
            z3.F$a r0 = r3.L()
            r1.l(r0)
            return
        L126:
            java.lang.Object r1 = r0.f1613b
            C3.F r1 = (C3.F) r1
            r1.getClass()
            android.content.IntentFilter r2 = new android.content.IntentFilter
            r2.<init>()
            java.lang.String r3 = "android.net.conn.CONNECTIVITY_CHANGE"
            r2.addAction(r3)
            C3.F$c r3 = new C3.F$c
            r3.<init>(r1)
            java.lang.Object r0 = r0.f1614c
            android.content.Context r0 = (android.content.Context) r0
            r0.registerReceiver(r3, r2)
            return
    }
}

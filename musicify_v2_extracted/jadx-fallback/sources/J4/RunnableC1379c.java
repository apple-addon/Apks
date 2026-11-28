package J4;

/* JADX INFO: renamed from: J4.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1379c implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8449b;

    public /* synthetic */ RunnableC1379c(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8448a = r2
            r0.f8449b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r21 = this;
            r0 = r21
            r1 = 0
            r2 = 1
            java.lang.Object r3 = r0.f8449b
            int r0 = r0.f8448a
            switch(r0) {
                case 0: goto L108;
                case 1: goto Lf1;
                case 2: goto L37;
                case 3: goto L28;
                default: goto Lb;
            }
        Lb:
            androidx.compose.ui.platform.a r3 = (androidx.compose.ui.platform.a) r3
            r3.f30046d1 = r1
            android.view.MotionEvent r0 = r3.f30029V0
            kotlin.jvm.internal.l.d(r0)
            int r1 = r0.getActionMasked()
            r2 = 10
            if (r1 != r2) goto L20
            r3.N(r0)
            return
        L20:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "The ACTION_HOVER_EXIT event was not cleared."
            r0.<init>(r1)
            throw r0
        L28:
            com.apple.android.music.player.fragment.Z r3 = (com.apple.android.music.player.fragment.Z) r3
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = r3.f46724a
            android.widget.PopupWindow r0 = r0.f46567l1
            com.apple.android.music.player.fragment.Z$a r1 = new com.apple.android.music.player.fragment.Z$a
            r1.<init>(r3)
            r0.setOnDismissListener(r1)
            return
        L37:
            Q0.a r3 = (Q0.a) r3
            boolean r0 = r3.e()
            androidx.compose.ui.platform.a r4 = r3.f15586a
            if (r0 != 0) goto L43
            goto Le6
        L43:
            java.lang.String r0 = "ContentCapture:changeChecker"
            android.os.Trace.beginSection(r0)
            r4.x(r2)     // Catch: java.lang.Throwable -> Lec
            F.B<p1.X0> r0 = r3.f15596x     // Catch: java.lang.Throwable -> Lec
            int[] r5 = r0.f3640b     // Catch: java.lang.Throwable -> Lec
            long[] r0 = r0.f3639a     // Catch: java.lang.Throwable -> Lec
            int r6 = r0.length     // Catch: java.lang.Throwable -> Lec
            int r6 = r6 + (-2)
            if (r6 < 0) goto Lbf
            r7 = r1
        L57:
            r8 = r0[r7]     // Catch: java.lang.Throwable -> Lec
            long r10 = ~r8     // Catch: java.lang.Throwable -> Lec
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto Lb5
            int r10 = r7 - r6
            int r10 = ~r10     // Catch: java.lang.Throwable -> Lec
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r1
        L71:
            if (r12 >= r10) goto Lb0
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto La7
            int r13 = r7 << 3
            int r13 = r13 + r12
            r15 = r5[r13]     // Catch: java.lang.Throwable -> Lec
            F.k r13 = r3.d()     // Catch: java.lang.Throwable -> Lec
            boolean r13 = r13.a(r15)     // Catch: java.lang.Throwable -> Lec
            if (r13 != 0) goto La7
            java.util.ArrayList r13 = r3.f15589d     // Catch: java.lang.Throwable -> Lec
            Q0.d r14 = new Q0.d     // Catch: java.lang.Throwable -> Lec
            r20 = r2
            long r1 = r3.l     // Catch: java.lang.Throwable -> Lec
            Q0.e r18 = Q0.e.VIEW_DISAPPEAR     // Catch: java.lang.Throwable -> Lec
            r19 = 0
            r16 = r1
            r14.<init>(r15, r16, r18, r19)     // Catch: java.lang.Throwable -> Lec
            r13.add(r14)     // Catch: java.lang.Throwable -> Lec
            Pj.c r1 = r3.f15593h     // Catch: java.lang.Throwable -> Lec
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lec
            r1.e(r2)     // Catch: java.lang.Throwable -> Lec
            goto La9
        La7:
            r20 = r2
        La9:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            r2 = r20
            r1 = 0
            goto L71
        Lb0:
            r20 = r2
            if (r10 != r11) goto Lbf
            goto Lb7
        Lb5:
            r20 = r2
        Lb7:
            if (r7 == r6) goto Lbf
            int r7 = r7 + 1
            r2 = r20
            r1 = 0
            goto L57
        Lbf:
            java.lang.String r0 = "ContentCapture:sendAppearEvents"
            android.os.Trace.beginSection(r0)     // Catch: java.lang.Throwable -> Lec
            w1.B r0 = r4.getSemanticsOwner()     // Catch: java.lang.Throwable -> Le7
            w1.y r0 = r0.a()     // Catch: java.lang.Throwable -> Le7
            p1.X0 r1 = r3.f15597y     // Catch: java.lang.Throwable -> Le7
            r3.g(r0, r1)     // Catch: java.lang.Throwable -> Le7
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Le7
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> Lec
            F.k r0 = r3.d()     // Catch: java.lang.Throwable -> Lec
            r3.b(r0)     // Catch: java.lang.Throwable -> Lec
            r3.k()     // Catch: java.lang.Throwable -> Lec
            r0 = 0
            r3.f15584H = r0     // Catch: java.lang.Throwable -> Lec
            android.os.Trace.endSection()
        Le6:
            return
        Le7:
            r0 = move-exception
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> Lec
            throw r0     // Catch: java.lang.Throwable -> Lec
        Lec:
            r0 = move-exception
            android.os.Trace.endSection()
            throw r0
        Lf1:
            J4.o1 r3 = (J4.C1441o1) r3
            boolean r0 = r3.f8852k
            if (r0 != 0) goto L107
            K4.x r0 = r3.f8850i
            K4.x$c r0 = r0.f10650a
            K4.A$h r0 = r0.f10663e
            K4.b r0 = r0.a()
            if (r0 == 0) goto L104
            goto L107
        L104:
            r3.s0()
        L107:
            return
        L108:
            android.net.Uri r0 = J4.C1384d.f8466g
            J4.d r3 = (J4.C1384d) r3
            r3.a()
            return
    }
}

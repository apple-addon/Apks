package p268mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M implements p268mh.InterfaceC5504a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final mh.M.a f65504h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f65505i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p268mh.C5514k f65506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.renderscript.RenderScript f65507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p268mh.U f65508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final X0.a f65509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Nj.J0 f65510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f65511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Y0.e f65512g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            mh.M$a r0 = new mh.M$a
            r0.<init>()
            p268mh.M.f65504h = r0
            r0 = 1
            p268mh.M.f65505i = r0
            return
    }

    public M(p268mh.C5514k r2) {
            r1 = this;
            r1.<init>()
            r1.f65506a = r2
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = p291o1.C5567i.a(r2, r0)
            android.content.Context r0 = (android.content.Context) r0
            android.renderscript.RenderScript r0 = android.renderscript.RenderScript.create(r0)
            r1.f65507b = r0
            X0.a r0 = new X0.a
            r0.<init>()
            r1.f65509d = r0
            z0.E1 r0 = p312p1.C5675o0.f67965g
            java.lang.Object r2 = p291o1.C5567i.a(r2, r0)
            V0.I r2 = (V0.I) r2
            Y0.e r2 = r2.c()
            r1.f65512g = r2
            return
    }

    public static final java.lang.Object c(p268mh.M r11, Y0.e r12, float r13, p150gi.c r14) {
            r0 = 1
            r11.getClass()
            boolean r1 = r14 instanceof p268mh.P
            if (r1 == 0) goto L17
            r1 = r14
            mh.P r1 = (p268mh.P) r1
            int r2 = r1.f65530k
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.f65530k = r2
            goto L1c
        L17:
            mh.P r1 = new mh.P
            r1.<init>(r11, r14)
        L1c:
            java.lang.Object r14 = r1.f65528h
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f65530k
            r4 = 0
            r5 = 2
            if (r3 == 0) goto L6d
            if (r3 == r0) goto L4c
            if (r3 != r5) goto L44
            int r11 = r1.f65527g
            java.lang.Object r12 = r1.f65524d
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r13 = r1.f65523c
            mh.U r13 = (p268mh.U) r13
            java.lang.Object r0 = r1.f65522b
            r2 = r0
            java.lang.String r2 = (java.lang.String) r2
            mh.M r0 = r1.f65521a
            p020ai.r.b(r14)     // Catch: java.lang.Throwable -> L40
            goto L120
        L40:
            r0 = move-exception
            r13 = r0
            goto L175
        L44:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L4c:
            int r11 = r1.f65527g
            float r13 = r1.f65526f
            java.lang.String r12 = r1.f65525e
            java.lang.Object r3 = r1.f65524d
            mh.U r3 = (p268mh.U) r3
            java.lang.Object r6 = r1.f65523c
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r1.f65522b
            Y0.e r7 = (Y0.e) r7
            mh.M r8 = r1.f65521a
            p020ai.r.b(r14)     // Catch: java.lang.Throwable -> L69
            r14 = r3
            r3 = r12
            r12 = r11
            r11 = r8
            goto Le7
        L69:
            r0 = move-exception
            r13 = r0
            goto L1b8
        L6d:
            p020ai.r.b(r14)
            java.lang.String r6 = "Haze-RenderScriptBlurEffect-updateSurface"
            p415u5.a.a(r4, r6)
            long r7 = r12.f26561u     // Catch: java.lang.Throwable -> L1c0
            mh.U r14 = r11.f65508c     // Catch: java.lang.Throwable -> L1c3
            if (r14 == 0) goto L84
            long r9 = r14.f65535b     // Catch: java.lang.Throwable -> L1c3
            boolean r3 = O1.l.b(r9, r7)     // Catch: java.lang.Throwable -> L1c3
            if (r3 == 0) goto L84
            goto Laa
        L84:
            if (r14 == 0) goto L9c
            r14.f65541h = r0     // Catch: java.lang.Throwable -> L1c3
            android.renderscript.ScriptIntrinsicBlur r3 = r14.f65536c     // Catch: java.lang.Throwable -> L1c3
            r3.destroy()     // Catch: java.lang.Throwable -> L1c3
            android.renderscript.Allocation r3 = r14.f65537d     // Catch: java.lang.Throwable -> L1c3
            r3.destroy()     // Catch: java.lang.Throwable -> L1c3
            android.renderscript.Allocation r3 = r14.f65538e     // Catch: java.lang.Throwable -> L1c3
            r3.destroy()     // Catch: java.lang.Throwable -> L1c3
            android.renderscript.RenderScript r14 = r14.f65534a     // Catch: java.lang.Throwable -> L1c3
            r14.destroy()     // Catch: java.lang.Throwable -> L1c3
        L9c:
            mh.U r14 = new mh.U     // Catch: java.lang.Throwable -> L1c3
            android.renderscript.RenderScript r3 = r11.f65507b     // Catch: java.lang.Throwable -> L1c3
            java.lang.String r9 = "renderScript"
            kotlin.jvm.internal.l.f(r3, r9)     // Catch: java.lang.Throwable -> L1c3
            r14.<init>(r3, r7)     // Catch: java.lang.Throwable -> L1c3
            r11.f65508c = r14     // Catch: java.lang.Throwable -> L1c3
        Laa:
            java.lang.String r3 = "Haze-RenderScriptBlurEffect-updateSurface-drawLayerToSurface"
            p415u5.a.a(r4, r3)     // Catch: java.lang.Throwable -> L1c0
            android.renderscript.Allocation r7 = r14.f65537d     // Catch: java.lang.Throwable -> L1b5
            android.view.Surface r7 = r7.getSurface()     // Catch: java.lang.Throwable -> L1b5
            java.lang.String r8 = "getSurface(...)"
            kotlin.jvm.internal.l.f(r7, r8)     // Catch: java.lang.Throwable -> L1b5
            mh.k r8 = r11.f65506a     // Catch: java.lang.Throwable -> L1b2
            o1.E r8 = p291o1.C5571k.g(r8)     // Catch: java.lang.Throwable -> L1b2
            O1.c r8 = r8.f66481b0     // Catch: java.lang.Throwable -> L1b2
            X0.a r9 = r11.f65509d     // Catch: java.lang.Throwable -> L1af
            p268mh.S.a(r7, r12, r8, r9)     // Catch: java.lang.Throwable -> L1af
            r1.f65521a = r11     // Catch: java.lang.Throwable -> L1af
            r1.f65522b = r12     // Catch: java.lang.Throwable -> L1af
            r1.f65523c = r6     // Catch: java.lang.Throwable -> L1af
            r1.f65524d = r14     // Catch: java.lang.Throwable -> L1af
            r1.f65525e = r3     // Catch: java.lang.Throwable -> L1af
            r1.f65526f = r13     // Catch: java.lang.Throwable -> L1af
            r1.f65527g = r4     // Catch: java.lang.Throwable -> L1af
            r1.f65530k = r0     // Catch: java.lang.Throwable -> L1af
            Pj.c r7 = r14.f65540g     // Catch: java.lang.Throwable -> L1a9
            java.lang.Object r7 = r7.F(r1)     // Catch: java.lang.Throwable -> L1a9
            if (r7 != r2) goto Le0
            goto Le2
        Le0:
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1a9
        Le2:
            if (r7 != r2) goto Le5
            goto L11a
        Le5:
            r7 = r12
            r12 = r4
        Le7:
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1a2
            p415u5.a.c(r4, r3)     // Catch: java.lang.Throwable -> L179
            mh.k r3 = r11.f65506a     // Catch: java.lang.Throwable -> L179
            boolean r8 = r3.f14366H     // Catch: java.lang.Throwable -> L179
            if (r8 != 0) goto Lf4
            goto L19c
        Lf4:
            r8 = 0
            int r8 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r8 <= 0) goto L17e
            java.lang.String r3 = "Haze-RenderScriptBlurEffect-updateSurface-applyBlur"
            p415u5.a.a(r4, r3)     // Catch: java.lang.Throwable -> L179
            Xj.c r0 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L170
            mh.Q r7 = new mh.Q     // Catch: java.lang.Throwable -> L170
            r8 = 0
            r7.<init>(r14, r13, r8)     // Catch: java.lang.Throwable -> L170
            r1.f65521a = r11     // Catch: java.lang.Throwable -> L170
            r1.f65522b = r6     // Catch: java.lang.Throwable -> L170
            r1.f65523c = r14     // Catch: java.lang.Throwable -> L170
            r1.f65524d = r3     // Catch: java.lang.Throwable -> L170
            r1.f65525e = r8     // Catch: java.lang.Throwable -> L170
            r1.f65527g = r12     // Catch: java.lang.Throwable -> L170
            r1.f65530k = r5     // Catch: java.lang.Throwable -> L170
            java.lang.Object r13 = Nj.C1699g.f(r0, r7, r1)     // Catch: java.lang.Throwable -> L170
            if (r13 != r2) goto L11b
        L11a:
            return r2
        L11b:
            r0 = r11
            r11 = r12
            r13 = r14
            r12 = r3
            r2 = r6
        L120:
            kotlin.Unit r14 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L40
            p415u5.a.c(r4, r12)     // Catch: java.lang.Throwable -> L16d
            java.lang.String r12 = "Haze-RenderScriptBlurEffect-updateSurface-drawToContentLayer"
            p415u5.a.b(r12)     // Catch: java.lang.Throwable -> L16d
            android.graphics.Bitmap r12 = r13.f65539f     // Catch: java.lang.Throwable -> L167
            Y0.e r3 = r0.f65512g     // Catch: java.lang.Throwable -> L167
            mh.k r13 = r0.f65506a
            o1.E r14 = p291o1.C5571k.g(r13)     // Catch: java.lang.Throwable -> L167
            O1.c r4 = r14.f66481b0     // Catch: java.lang.Throwable -> L167
            z0.E1 r14 = p312p1.C5675o0.f67971n     // Catch: java.lang.Throwable -> L167
            java.lang.Object r13 = p291o1.C5567i.a(r13, r14)     // Catch: java.lang.Throwable -> L167
            r5 = r13
            O1.n r5 = (O1.n) r5     // Catch: java.lang.Throwable -> L167
            int r13 = r12.getWidth()     // Catch: java.lang.Throwable -> L167
            int r14 = r12.getHeight()     // Catch: java.lang.Throwable -> L167
            long r0 = (long) r13     // Catch: java.lang.Throwable -> L167
            r13 = 32
            long r0 = r0 << r13
            long r13 = (long) r14     // Catch: java.lang.Throwable -> L167
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r13 = r13 & r6
            long r6 = r0 | r13
            Di.r r8 = new Di.r     // Catch: java.lang.Throwable -> L167
            r13 = 3
            r8.<init>(r12, r13)     // Catch: java.lang.Throwable -> L167
            r3.g(r4, r5, r6, r8)     // Catch: java.lang.Throwable -> L167
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L16d
            r12 = r11
            r6 = r2
            goto L19c
        L163:
            r4 = r11
            r6 = r2
            goto L1c6
        L167:
            r0 = move-exception
            r12 = r0
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L16d
            throw r12     // Catch: java.lang.Throwable -> L16d
        L16d:
            r0 = move-exception
            r12 = r0
            goto L163
        L170:
            r0 = move-exception
            r13 = r0
            r11 = r12
            r12 = r3
            r2 = r6
        L175:
            p415u5.a.c(r4, r12)     // Catch: java.lang.Throwable -> L16d
            throw r13     // Catch: java.lang.Throwable -> L16d
        L179:
            r0 = move-exception
            r11 = r0
            r4 = r12
        L17c:
            r12 = r11
            goto L1c6
        L17e:
            r13 = r0
            Y0.e r0 = r11.f65512g     // Catch: java.lang.Throwable -> L179
            o1.E r14 = p291o1.C5571k.g(r3)     // Catch: java.lang.Throwable -> L179
            O1.c r1 = r14.f66481b0     // Catch: java.lang.Throwable -> L179
            mh.k r11 = r11.f65506a     // Catch: java.lang.Throwable -> L179
            z0.E1 r14 = p312p1.C5675o0.f67971n     // Catch: java.lang.Throwable -> L179
            java.lang.Object r11 = p291o1.C5567i.a(r11, r14)     // Catch: java.lang.Throwable -> L179
            r2 = r11
            O1.n r2 = (O1.n) r2     // Catch: java.lang.Throwable -> L179
            long r3 = r7.f26561u     // Catch: java.lang.Throwable -> L179
            Vi.c r5 = new Vi.c     // Catch: java.lang.Throwable -> L179
            r5.<init>(r7, r13)     // Catch: java.lang.Throwable -> L179
            r0.g(r1, r2, r3, r5)     // Catch: java.lang.Throwable -> L179
        L19c:
            p415u5.a.c(r12, r6)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L1a2:
            r0 = move-exception
            r13 = r0
            r11 = r12
            r12 = r3
            goto L1b8
        L1a7:
            r13 = r11
            goto L1ac
        L1a9:
            r0 = move-exception
            r11 = r0
            goto L1a7
        L1ac:
            r12 = r3
            r11 = r4
            goto L1b8
        L1af:
            r0 = move-exception
            r13 = r0
            goto L1ac
        L1b2:
            r0 = move-exception
            r11 = r0
            goto L1a7
        L1b5:
            r0 = move-exception
            r11 = r0
            goto L1a7
        L1b8:
            p415u5.a.c(r4, r12)     // Catch: java.lang.Throwable -> L1bc
            throw r13     // Catch: java.lang.Throwable -> L1bc
        L1bc:
            r0 = move-exception
            r12 = r0
            r4 = r11
            goto L1c6
        L1c0:
            r0 = move-exception
            r12 = r0
            goto L1c6
        L1c3:
            r0 = move-exception
            r11 = r0
            goto L17c
        L1c6:
            p415u5.a.c(r4, r6)
            throw r12
    }

    @Override // p268mh.InterfaceC5504a
    public final void a(X0.c r14) {
            r13 = this;
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            mh.k r2 = r13.f65506a
            java.lang.Object r0 = p291o1.C5567i.a(r2, r0)
            r9 = r0
            android.content.Context r9 = (android.content.Context) r9
            long r6 = r2.f65575b0
            kotlin.jvm.internal.C r8 = new kotlin.jvm.internal.C
            r8.<init>()
            float r0 = p268mh.C5516m.a(r2)
            r8.f62966a = r0
            kotlin.jvm.internal.C r0 = new kotlin.jvm.internal.C
            r0.<init>()
            float r1 = r8.f62966a
            r14.getDensity()
            float r3 = p268mh.C5516m.f(r2)
            float r3 = r14.A1(r3)
            float r3 = r3 * r1
            r0.f62966a = r3
            r1 = 1103626240(0x41c80000, float:25.0)
            int r4 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r4 <= 0) goto L3c
            float r4 = r8.f62966a
            float r3 = r1 / r3
            float r3 = r3 * r4
            r8.f62966a = r3
            r0.f62966a = r1
        L3c:
            Y0.e r10 = r13.f65512g
            long r3 = r10.f26561u
            r11 = 0
            boolean r1 = O1.l.b(r3, r11)
            if (r1 == 0) goto L49
            goto L58
        L49:
            Nj.J0 r1 = r13.f65510e
            if (r1 == 0) goto L58
            boolean r1 = r1.isActive()
            r3 = 1
            if (r1 != r3) goto L58
            r13.f65511f = r3
            r1 = r14
            goto L97
        L58:
            r1 = 0
            r13.f65511f = r1
            float r3 = r8.f62966a
            long r4 = r2.f65574a0
            r1 = r14
            Y0.e r14 = p268mh.C5507d.a(r1, r2, r3, r4, r6)
            if (r14 == 0) goto L97
            boolean r3 = p268mh.C5516m.i(r2)
            r14.i(r3)
            long r3 = r10.f26561u
            boolean r3 = O1.l.b(r3, r11)
            r4 = 0
            if (r3 == 0) goto L7f
            mh.N r3 = new mh.N
            r3.<init>(r13, r14, r0, r4)
            Nj.C1699g.e(r3)
            goto L97
        L7f:
            Nj.G r3 = r2.f2()
            Xj.c r5 = Nj.Y.f13596a
            Oj.e r5 = Uj.q.f22955a
            Oj.e r5 = r5.z0()
            mh.O r10 = new mh.O
            r10.<init>(r13, r14, r0, r4)
            r14 = 2
            Nj.J0 r14 = Nj.C1699g.c(r3, r5, r4, r10, r14)
            r13.f65510e = r14
        L97:
            mh.K r3 = new mh.K
            r4 = r13
            r5 = r1
            r3.<init>(r4, r5, r6, r8, r9)
            p133g1.c.m(r2, r3)
            return
    }

    @Override // p268mh.InterfaceC5504a
    public final void b() {
            r2 = this;
            Nj.J0 r0 = r2.f65510e
            if (r0 == 0) goto L8
            r1 = 0
            r0.a(r1)
        L8:
            z0.E1 r0 = p312p1.C5675o0.f67965g
            mh.k r1 = r2.f65506a
            java.lang.Object r0 = p291o1.C5567i.a(r1, r0)
            V0.I r0 = (V0.I) r0
            Y0.e r1 = r2.f65512g
            r0.a(r1)
            mh.U r2 = r2.f65508c
            if (r2 == 0) goto L32
            r0 = 1
            r2.f65541h = r0
            android.renderscript.ScriptIntrinsicBlur r0 = r2.f65536c
            r0.destroy()
            android.renderscript.Allocation r0 = r2.f65537d
            r0.destroy()
            android.renderscript.Allocation r0 = r2.f65538e
            r0.destroy()
            android.renderscript.RenderScript r2 = r2.f65534a
            r2.destroy()
        L32:
            return
    }
}

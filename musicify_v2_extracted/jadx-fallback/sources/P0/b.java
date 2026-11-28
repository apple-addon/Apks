package P0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends P0.j implements p447w1.t, T0.InterfaceC2346n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P0.q f15249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p447w1.B f15250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f15251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p467x1.d f15252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f15253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.graphics.Rect f15254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.view.autofill.AutofillId f15255g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final F.C f15256h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f15257j;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15258a = null;

        static {
                y1.a[] r0 = p487y1.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                y1.a r1 = p487y1.a.On     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                y1.a r1 = p487y1.a.Off     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                P0.b.a.f15258a = r0
                return
        }
    }

    public b(P0.q r1, p447w1.B r2, androidx.compose.ui.platform.a r3, p467x1.d r4, java.lang.String r5) {
            r0 = this;
            r0.<init>()
            r0.f15249a = r1
            r0.f15250b = r2
            r0.f15251c = r3
            r0.f15252d = r4
            r0.f15253e = r5
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.f15254f = r1
            r1 = 1
            r3.setImportantForAutofill(r1)
            android.view.autofill.AutofillId r1 = r3.getAutofillId()
            if (r1 == 0) goto L29
            r0.f15255g = r1
            F.C r1 = new F.C
            r2 = 0
            r1.<init>(r2)
            r0.f15256h = r1
            return
        L29:
            java.lang.String r0 = "Required value was null."
            ai.h r0 = J3.C1336f.a(r0)
            throw r0
    }

    @Override // T0.InterfaceC2346n
    public final void a(T0.I r3, T0.J r4) {
            r2 = this;
            if (r3 == 0) goto L2b
            o1.E r3 = p291o1.C5571k.g(r3)
            if (r3 == 0) goto L2b
            w1.q r0 = r3.u()
            if (r0 == 0) goto L2b
            w1.K<w1.a<oi.l<z1.c, java.lang.Boolean>>> r1 = p447w1.C6561p.f80159g
            F.K<w1.K<?>, java.lang.Object> r0 = r0.f80178a
            boolean r1 = r0.a(r1)
            if (r1 != 0) goto L20
            w1.K<w1.a<oi.l<P0.p, java.lang.Boolean>>> r1 = p447w1.C6561p.f80160h
            boolean r0 = r0.a(r1)
            if (r0 == 0) goto L2b
        L20:
            int r3 = r3.f66480b
            P0.q r0 = r2.f15249a
            android.view.autofill.AutofillManager r0 = r0.f15276a
            androidx.compose.ui.platform.a r1 = r2.f15251c
            r0.notifyViewExited(r1, r3)
        L2b:
            if (r4 == 0) goto L5b
            o1.E r3 = p291o1.C5571k.g(r4)
            if (r3 == 0) goto L5b
            w1.q r4 = r3.u()
            if (r4 == 0) goto L5b
            w1.K<w1.a<oi.l<z1.c, java.lang.Boolean>>> r0 = p447w1.C6561p.f80159g
            F.K<w1.K<?>, java.lang.Object> r4 = r4.f80178a
            boolean r0 = r4.a(r0)
            if (r0 != 0) goto L4d
            w1.K<w1.a<oi.l<P0.p, java.lang.Boolean>>> r0 = p447w1.C6561p.f80160h
            boolean r4 = r4.a(r0)
            if (r4 == 0) goto L4c
            goto L4d
        L4c:
            return
        L4d:
            int r3 = r3.f66480b
            x1.d r4 = r2.f15252d
            x1.a r4 = r4.f82750a
            P0.c r0 = new P0.c
            r0.<init>(r2, r3)
            r4.e(r3, r0)
        L5b:
            return
    }

    @Override // p447w1.t
    public final void b(p291o1.E r10, p447w1.C6562q r11) {
            r9 = this;
            w1.q r0 = r10.u()
            int r10 = r10.f66480b
            r1 = 0
            if (r11 == 0) goto L16
            w1.K<z1.c> r2 = p447w1.D.f80054E
            java.lang.Object r2 = p447w1.r.a(r11, r2)
            z1.c r2 = (p507z1.C7015c) r2
            if (r2 == 0) goto L16
            java.lang.String r2 = r2.f86347b
            goto L17
        L16:
            r2 = r1
        L17:
            if (r0 == 0) goto L26
            w1.K<z1.c> r3 = p447w1.D.f80054E
            java.lang.Object r3 = p447w1.r.a(r0, r3)
            z1.c r3 = (p507z1.C7015c) r3
            if (r3 == 0) goto L26
            java.lang.String r3 = r3.f86347b
            goto L27
        L26:
            r3 = r1
        L27:
            P0.q r4 = r9.f15249a
            r5 = 0
            r6 = 1
            androidx.compose.ui.platform.a r7 = r9.f15251c
            if (r2 == r3) goto L52
            if (r2 != 0) goto L35
            r4.b(r7, r10, r6)
            goto L52
        L35:
            if (r3 != 0) goto L3b
            r4.b(r7, r10, r5)
            goto L52
        L3b:
            w1.K<P0.m> r2 = p447w1.D.f80082r
            java.lang.Object r2 = p447w1.r.a(r0, r2)
            P0.m r2 = (P0.m) r2
            P0.e r8 = P0.m.a.f15268a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r8)
            if (r2 == 0) goto L52
            android.view.autofill.AutofillValue r2 = android.view.autofill.AutofillValue.forText(r3)
            r4.a(r7, r10, r2)
        L52:
            if (r11 == 0) goto L5d
            w1.K<y1.a> r2 = p447w1.D.f80059J
            java.lang.Object r2 = p447w1.r.a(r11, r2)
            y1.a r2 = (p487y1.a) r2
            goto L5e
        L5d:
            r2 = r1
        L5e:
            if (r0 == 0) goto L69
            w1.K<y1.a> r3 = p447w1.D.f80059J
            java.lang.Object r3 = p447w1.r.a(r0, r3)
            y1.a r3 = (p487y1.a) r3
            goto L6a
        L69:
            r3 = r1
        L6a:
            if (r2 == r3) goto La9
            if (r2 != 0) goto L72
            r4.b(r7, r10, r6)
            goto La9
        L72:
            if (r3 != 0) goto L78
            r4.b(r7, r10, r5)
            goto La9
        L78:
            w1.K<P0.m> r2 = p447w1.D.f80082r
            java.lang.Object r2 = p447w1.r.a(r0, r2)
            P0.m r2 = (P0.m) r2
            P0.e r8 = P0.m.a.f15269b
            boolean r2 = kotlin.jvm.internal.l.c(r2, r8)
            if (r2 == 0) goto La9
            int[] r2 = P0.b.a.f15258a
            int r3 = r3.ordinal()
            r2 = r2[r3]
            if (r2 == r6) goto L9a
            r3 = 2
            if (r2 == r3) goto L97
            r2 = r1
            goto L9c
        L97:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            goto L9c
        L9a:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
        L9c:
            if (r2 == 0) goto La9
            boolean r2 = r2.booleanValue()
            android.view.autofill.AutofillValue r2 = android.view.autofill.AutofillValue.forToggle(r2)
            r4.a(r7, r10, r2)
        La9:
            if (r11 == 0) goto Lb4
            w1.K<P0.p> r2 = p447w1.D.f80083s
            java.lang.Object r2 = p447w1.r.a(r11, r2)
            P0.p r2 = (P0.p) r2
            goto Lb5
        Lb4:
            r2 = r1
        Lb5:
            if (r0 == 0) goto Lbf
            w1.K<P0.p> r1 = p447w1.D.f80083s
            java.lang.Object r1 = p447w1.r.a(r0, r1)
            P0.p r1 = (P0.p) r1
        Lbf:
            boolean r3 = kotlin.jvm.internal.l.c(r2, r1)
            if (r3 != 0) goto Ld8
            if (r2 != 0) goto Lcb
            r4.b(r7, r10, r6)
            goto Ld8
        Lcb:
            if (r1 != 0) goto Ld1
            r4.b(r7, r10, r5)
            goto Ld8
        Ld1:
            P0.g r1 = (P0.g) r1
            android.view.autofill.AutofillValue r1 = r1.f15265a
            r4.a(r7, r10, r1)
        Ld8:
            if (r11 == 0) goto Le6
            w1.K<P0.n> r1 = p447w1.D.f80081q
            F.K<w1.K<?>, java.lang.Object> r11 = r11.f80178a
            boolean r11 = r11.a(r1)
            if (r11 != r6) goto Le6
            r11 = r6
            goto Le7
        Le6:
            r11 = r5
        Le7:
            if (r0 == 0) goto Lf4
            w1.K<P0.n> r1 = p447w1.D.f80081q
            F.K<w1.K<?>, java.lang.Object> r0 = r0.f80178a
            boolean r0 = r0.a(r1)
            if (r0 != r6) goto Lf4
            r5 = r6
        Lf4:
            if (r11 == r5) goto L101
            F.C r9 = r9.f15256h
            if (r5 == 0) goto Lfe
            r9.b(r10)
            return
        Lfe:
            r9.e(r10)
        L101:
            return
    }
}

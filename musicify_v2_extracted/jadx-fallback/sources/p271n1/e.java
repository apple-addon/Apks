package p271n1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f65661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B0.c<p291o1.C5555c> f65662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B0.c<p271n1.c<?>> f65663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final B0.c<p291o1.E> f65664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final B0.c<p271n1.c<?>> f65665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f65666f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p271n1.e f65667a;

        public a(p271n1.e r1) {
                r0 = this;
                r0.f65667a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r9 = this;
                n1.e r9 = r9.f65667a
                r0 = 0
                r9.f65666f = r0
                java.util.HashSet r1 = new java.util.HashSet
                r1.<init>()
                B0.c<o1.E> r2 = r9.f65664d
                T[] r3 = r2.f755a
                int r4 = r2.f757c
                r5 = r0
            L11:
                B0.c<n1.c<?>> r6 = r9.f65665e
                if (r5 >= r4) goto L2d
                r7 = r3[r5]
                o1.E r7 = (p291o1.E) r7
                T[] r6 = r6.f755a
                r6 = r6[r5]
                n1.c r6 = (p271n1.c) r6
                o1.b0 r7 = r7.f66494i0
                O0.i$c r7 = r7.f66680f
                boolean r8 = r7.f14366H
                if (r8 == 0) goto L2a
                p271n1.e.b(r7, r6, r1)
            L2a:
                int r5 = r5 + 1
                goto L11
            L2d:
                r2.o()
                r6.o()
                B0.c<o1.c> r2 = r9.f65662b
                T[] r3 = r2.f755a
                int r4 = r2.f757c
            L39:
                B0.c<n1.c<?>> r5 = r9.f65663c
                if (r0 >= r4) goto L51
                r6 = r3[r0]
                o1.c r6 = (p291o1.C5555c) r6
                T[] r5 = r5.f755a
                r5 = r5[r0]
                n1.c r5 = (p271n1.c) r5
                boolean r7 = r6.f14366H
                if (r7 == 0) goto L4e
                p271n1.e.b(r6, r5, r1)
            L4e:
                int r0 = r0 + 1
                goto L39
            L51:
                r2.o()
                r5.o()
                java.util.Iterator r9 = r1.iterator()
            L5b:
                boolean r0 = r9.hasNext()
                if (r0 == 0) goto L6b
                java.lang.Object r0 = r9.next()
                o1.c r0 = (p291o1.C5555c) r0
                r0.t2()
                goto L5b
            L6b:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    public e(androidx.compose.ui.platform.a r4) {
            r3 = this;
            r3.<init>()
            r3.f65661a = r4
            B0.c r4 = new B0.c
            r0 = 16
            o1.c[] r1 = new p291o1.C5555c[r0]
            r2 = 0
            r4.<init>(r2, r1)
            r3.f65662b = r4
            B0.c r4 = new B0.c
            n1.c[] r1 = new p271n1.c[r0]
            r4.<init>(r2, r1)
            r3.f65663c = r4
            B0.c r4 = new B0.c
            o1.E[] r1 = new p291o1.E[r0]
            r4.<init>(r2, r1)
            r3.f65664d = r4
            B0.c r4 = new B0.c
            n1.c[] r0 = new p271n1.c[r0]
            r4.<init>(r2, r0)
            r3.f65665e = r4
            return
    }

    public static void b(O0.i.c r11, p271n1.c r12, java.util.HashSet r13) {
            O0.i$c r0 = r11.f14367a
            boolean r0 = r0.f14366H
            if (r0 != 0) goto Lb
            java.lang.String r0 = "visitSubtreeIf called on an unattached node"
            p234l1.a.b(r0)
        Lb:
            B0.c r0 = new B0.c
            r1 = 16
            O0.i$c[] r2 = new O0.i.c[r1]
            r3 = 0
            r0.<init>(r3, r2)
            O0.i$c r11 = r11.f14367a
            O0.i$c r2 = r11.f14372f
            if (r2 != 0) goto L1f
            p291o1.C5571k.a(r0, r11)
            goto L22
        L1f:
            r0.e(r2)
        L22:
            int r11 = r0.f757c
            if (r11 == 0) goto Lb3
            int r11 = r11 + (-1)
            java.lang.Object r11 = r0.t(r11)
            O0.i$c r11 = (O0.i.c) r11
            int r2 = r11.f14370d
            r2 = r2 & 32
            if (r2 == 0) goto Lae
            r2 = r11
        L35:
            if (r2 == 0) goto Lae
            boolean r4 = r2.f14366H
            if (r4 == 0) goto Lae
            int r4 = r2.f14369c
            r4 = r4 & 32
            if (r4 == 0) goto Lab
            r4 = 0
            r5 = r2
            r6 = r4
        L44:
            if (r5 == 0) goto Lab
            boolean r7 = r5 instanceof p271n1.f
            if (r7 == 0) goto L6f
            n1.f r5 = (p271n1.f) r5
            boolean r7 = r5 instanceof p291o1.C5555c
            if (r7 == 0) goto L64
            r7 = r5
            o1.c r7 = (p291o1.C5555c) r7
            O0.i$b r8 = r7.f66691L
            boolean r8 = r8 instanceof p271n1.d
            if (r8 == 0) goto L64
            java.util.HashSet<n1.c<?>> r7 = r7.f66694T
            boolean r7 = r7.contains(r12)
            if (r7 == 0) goto L64
            r13.add(r5)
        L64:
            de.f r5 = r5.e0()
            boolean r5 = r5.H0(r12)
            if (r5 == 0) goto La6
            goto L22
        L6f:
            int r7 = r5.f14369c
            r7 = r7 & 32
            if (r7 == 0) goto La6
            boolean r7 = r5 instanceof p291o1.AbstractC5575m
            if (r7 == 0) goto La6
            r7 = r5
            o1.m r7 = (p291o1.AbstractC5575m) r7
            O0.i$c r7 = r7.f66782M
            r8 = r3
        L7f:
            r9 = 1
            if (r7 == 0) goto La3
            int r10 = r7.f14369c
            r10 = r10 & 32
            if (r10 == 0) goto La0
            int r8 = r8 + 1
            if (r8 != r9) goto L8e
            r5 = r7
            goto La0
        L8e:
            if (r6 != 0) goto L97
            B0.c r6 = new B0.c
            O0.i$c[] r9 = new O0.i.c[r1]
            r6.<init>(r3, r9)
        L97:
            if (r5 == 0) goto L9d
            r6.e(r5)
            r5 = r4
        L9d:
            r6.e(r7)
        La0:
            O0.i$c r7 = r7.f14372f
            goto L7f
        La3:
            if (r8 != r9) goto La6
            goto L44
        La6:
            O0.i$c r5 = p291o1.C5571k.b(r6)
            goto L44
        Lab:
            O0.i$c r2 = r2.f14372f
            goto L35
        Lae:
            p291o1.C5571k.a(r0, r11)
            goto L22
        Lb3:
            return
    }

    public final void a() {
            r1 = this;
            boolean r0 = r1.f65666f
            if (r0 != 0) goto L11
            r0 = 1
            r1.f65666f = r0
            n1.e$a r0 = new n1.e$a
            r0.<init>(r1)
            androidx.compose.ui.platform.a r1 = r1.f65661a
            r1.I(r0)
        L11:
            return
    }
}

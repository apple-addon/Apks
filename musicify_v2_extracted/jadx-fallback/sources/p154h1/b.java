package p154h1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p154h1.g f59007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p154h1.g f59008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlin.jvm.internal.n f59009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Nj.G f59010d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<Nj.G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p154h1.b f59011a;

        public a(p154h1.b r1) {
                r0 = this;
                r0.f59011a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final Nj.G invoke() {
                r0 = this;
                h1.b r0 = r0.f59011a
                Nj.G r0 = r0.f59010d
                return r0
        }
    }

    public b() {
            r1 = this;
            r1.<init>()
            h1.b$a r0 = new h1.b$a
            r0.<init>(r1)
            r1.f59009c = r0
            return
    }

    public final java.lang.Object a(long r18, long r20, p150gi.c r22) {
            r17 = this;
            r0 = r17
            r1 = r22
            boolean r2 = r1 instanceof p154h1.c
            if (r2 == 0) goto L18
            r2 = r1
            h1.c r2 = (p154h1.c) r2
            int r3 = r2.f59014c
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f59014c = r3
        L16:
            r8 = r2
            goto L1e
        L18:
            h1.c r2 = new h1.c
            r2.<init>(r0, r1)
            goto L16
        L1e:
            java.lang.Object r1 = r8.f59012a
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r8.f59014c
            r4 = 1
            r5 = 2
            if (r3 == 0) goto L3e
            if (r3 == r4) goto L39
            if (r3 != r5) goto L31
            p020ai.r.b(r1)
            goto L1ce
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L39:
            p020ai.r.b(r1)
            goto L113
        L3e:
            p020ai.r.b(r1)
            h1.g r1 = r0.f59007a
            r3 = 16
            r6 = 0
            java.lang.Class<h1.g> r7 = p154h1.g.class
            r9 = 262144(0x40000, float:3.67342E-40)
            java.lang.String r10 = "visitAncestors called on an unattached node"
            if (r1 == 0) goto Lfa
            boolean r12 = r1.f14366H
            if (r12 == 0) goto Lfa
            O0.i$c r12 = r1.f14367a
            boolean r12 = r12.f14366H
            if (r12 != 0) goto L5b
            p234l1.a.b(r10)
        L5b:
            O0.i$c r12 = r1.f14367a
            O0.i$c r12 = r12.f14371e
            o1.E r13 = p291o1.C5571k.g(r1)
        L63:
            if (r13 == 0) goto Lf4
            o1.b0 r14 = r13.f66494i0
            O0.i$c r14 = r14.f66680f
            int r14 = r14.f14370d
            r14 = r14 & r9
            if (r14 == 0) goto Lde
        L6e:
            if (r12 == 0) goto Lde
            int r14 = r12.f14369c
            r14 = r14 & r9
            if (r14 == 0) goto Ld6
            r14 = r12
            r15 = 0
        L77:
            if (r14 == 0) goto Ld6
            r22 = r9
            boolean r9 = r14 instanceof p291o1.L0
            if (r9 == 0) goto L97
            o1.L0 r14 = (p291o1.L0) r14
            java.lang.Object r9 = r1.x()
            java.lang.Object r11 = r14.x()
            boolean r9 = kotlin.jvm.internal.l.c(r9, r11)
            if (r9 == 0) goto Ld1
            java.lang.Class r9 = r14.getClass()
            if (r7 != r9) goto Ld1
            goto Lf7
        L97:
            int r9 = r14.f14369c
            r9 = r9 & r22
            if (r9 == 0) goto Ld1
            boolean r9 = r14 instanceof p291o1.AbstractC5575m
            if (r9 == 0) goto Ld1
            r9 = r14
            o1.m r9 = (p291o1.AbstractC5575m) r9
            O0.i$c r9 = r9.f66782M
            r11 = r6
        La7:
            if (r9 == 0) goto Lcb
            int r5 = r9.f14369c
            r5 = r5 & r22
            if (r5 == 0) goto Lc7
            int r11 = r11 + 1
            if (r11 != r4) goto Lb5
            r14 = r9
            goto Lc7
        Lb5:
            if (r15 != 0) goto Lbe
            B0.c r15 = new B0.c
            O0.i$c[] r5 = new O0.i.c[r3]
            r15.<init>(r6, r5)
        Lbe:
            if (r14 == 0) goto Lc4
            r15.e(r14)
            r14 = 0
        Lc4:
            r15.e(r9)
        Lc7:
            O0.i$c r9 = r9.f14372f
            r5 = 2
            goto La7
        Lcb:
            if (r11 != r4) goto Ld1
        Lcd:
            r9 = r22
            r5 = 2
            goto L77
        Ld1:
            O0.i$c r14 = p291o1.C5571k.b(r15)
            goto Lcd
        Ld6:
            r22 = r9
            O0.i$c r12 = r12.f14371e
            r9 = r22
            r5 = 2
            goto L6e
        Lde:
            r22 = r9
            o1.E r13 = r13.H()
            if (r13 == 0) goto Lee
            o1.b0 r5 = r13.f66494i0
            if (r5 == 0) goto Lee
            o1.I0 r5 = r5.f66679e
            r12 = r5
            goto Lef
        Lee:
            r12 = 0
        Lef:
            r9 = r22
            r5 = 2
            goto L63
        Lf4:
            r22 = r9
            r14 = 0
        Lf7:
            h1.g r14 = (p154h1.g) r14
            goto Lfd
        Lfa:
            r22 = r9
            r14 = 0
        Lfd:
            r11 = 0
            if (r14 != 0) goto L119
            h1.g r3 = r0.f59008b
            if (r3 == 0) goto L1d2
            r8.f59014c = r4
            r4 = r18
            r6 = r20
            java.lang.Object r1 = r3.z(r4, r6, r8)
            if (r1 != r2) goto L113
            goto L1cd
        L113:
            O1.s r1 = (O1.s) r1
            long r11 = r1.f14413a
            goto L1d2
        L119:
            h1.g r0 = r0.f59007a
            if (r0 == 0) goto L1bd
            boolean r1 = r0.f14366H
            if (r1 == 0) goto L1bd
            O0.i$c r1 = r0.f14367a
            boolean r1 = r1.f14366H
            if (r1 != 0) goto L12a
            p234l1.a.b(r10)
        L12a:
            O0.i$c r1 = r0.f14367a
            O0.i$c r1 = r1.f14371e
            o1.E r5 = p291o1.C5571k.g(r0)
        L132:
            if (r5 == 0) goto L1b5
            o1.b0 r9 = r5.f66494i0
            O0.i$c r9 = r9.f66680f
            int r9 = r9.f14370d
            r9 = r9 & r22
            if (r9 == 0) goto L1a5
        L13e:
            if (r1 == 0) goto L1a5
            int r9 = r1.f14369c
            r9 = r9 & r22
            if (r9 == 0) goto L1a2
            r9 = r1
            r10 = 0
        L148:
            if (r9 == 0) goto L1a2
            boolean r13 = r9 instanceof p291o1.L0
            if (r13 == 0) goto L167
            o1.L0 r9 = (p291o1.L0) r9
            java.lang.Object r13 = r0.x()
            java.lang.Object r14 = r9.x()
            boolean r13 = kotlin.jvm.internal.l.c(r13, r14)
            if (r13 == 0) goto L19d
            java.lang.Class r13 = r9.getClass()
            if (r7 != r13) goto L19d
            r16 = r9
            goto L1b7
        L167:
            int r13 = r9.f14369c
            r13 = r13 & r22
            if (r13 == 0) goto L19d
            boolean r13 = r9 instanceof p291o1.AbstractC5575m
            if (r13 == 0) goto L19d
            r13 = r9
            o1.m r13 = (p291o1.AbstractC5575m) r13
            O0.i$c r13 = r13.f66782M
            r14 = r6
        L177:
            if (r13 == 0) goto L19a
            int r15 = r13.f14369c
            r15 = r15 & r22
            if (r15 == 0) goto L197
            int r14 = r14 + 1
            if (r14 != r4) goto L185
            r9 = r13
            goto L197
        L185:
            if (r10 != 0) goto L18e
            B0.c r10 = new B0.c
            O0.i$c[] r15 = new O0.i.c[r3]
            r10.<init>(r6, r15)
        L18e:
            if (r9 == 0) goto L194
            r10.e(r9)
            r9 = 0
        L194:
            r10.e(r13)
        L197:
            O0.i$c r13 = r13.f14372f
            goto L177
        L19a:
            if (r14 != r4) goto L19d
            goto L148
        L19d:
            O0.i$c r9 = p291o1.C5571k.b(r10)
            goto L148
        L1a2:
            O0.i$c r1 = r1.f14371e
            goto L13e
        L1a5:
            o1.E r5 = r5.H()
            if (r5 == 0) goto L1b2
            o1.b0 r1 = r5.f66494i0
            if (r1 == 0) goto L1b2
            o1.I0 r1 = r1.f66679e
            goto L132
        L1b2:
            r1 = 0
            goto L132
        L1b5:
            r16 = 0
        L1b7:
            r0 = r16
            h1.g r0 = (p154h1.g) r0
            r3 = r0
            goto L1be
        L1bd:
            r3 = 0
        L1be:
            if (r3 == 0) goto L1d2
            r0 = 2
            r8.f59014c = r0
            r4 = r18
            r6 = r20
            java.lang.Object r1 = r3.z(r4, r6, r8)
            if (r1 != r2) goto L1ce
        L1cd:
            return r2
        L1ce:
            O1.s r1 = (O1.s) r1
            long r11 = r1.f14413a
        L1d2:
            O1.s r0 = new O1.s
            r0.<init>(r11)
            return r0
    }

    public final java.lang.Object b(long r13, p150gi.c r15) {
            r12 = this;
            boolean r0 = r15 instanceof p154h1.d
            if (r0 == 0) goto L13
            r0 = r15
            h1.d r0 = (p154h1.d) r0
            int r1 = r0.f59017c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f59017c = r1
            goto L18
        L13:
            h1.d r0 = new h1.d
            r0.<init>(r12, r15)
        L18:
            java.lang.Object r15 = r0.f59015a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f59017c
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L28
            p020ai.r.b(r15)
            goto Le2
        L28:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L30:
            p020ai.r.b(r15)
            h1.g r12 = r12.f59007a
            r15 = 0
            if (r12 == 0) goto Ld7
            boolean r2 = r12.f14366H
            if (r2 == 0) goto Ld7
            O0.i$c r2 = r12.f14367a
            boolean r2 = r2.f14366H
            if (r2 != 0) goto L47
            java.lang.String r2 = "visitAncestors called on an unattached node"
            p234l1.a.b(r2)
        L47:
            O0.i$c r2 = r12.f14367a
            O0.i$c r2 = r2.f14371e
            o1.E r4 = p291o1.C5571k.g(r12)
        L4f:
            if (r4 == 0) goto Ld5
            o1.b0 r5 = r4.f66494i0
            O0.i$c r5 = r5.f66680f
            int r5 = r5.f14370d
            r6 = 262144(0x40000, float:3.67342E-40)
            r5 = r5 & r6
            if (r5 == 0) goto Lc4
        L5c:
            if (r2 == 0) goto Lc4
            int r5 = r2.f14369c
            r5 = r5 & r6
            if (r5 == 0) goto Lc1
            r7 = r15
            r5 = r2
        L65:
            if (r5 == 0) goto Lc1
            boolean r8 = r5 instanceof p291o1.L0
            if (r8 == 0) goto L85
            o1.L0 r5 = (p291o1.L0) r5
            java.lang.Object r8 = r12.x()
            java.lang.Object r9 = r5.x()
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 == 0) goto Lbc
            java.lang.Class r8 = r5.getClass()
            java.lang.Class<h1.g> r9 = p154h1.g.class
            if (r9 != r8) goto Lbc
            r15 = r5
            goto Ld5
        L85:
            int r8 = r5.f14369c
            r8 = r8 & r6
            if (r8 == 0) goto Lbc
            boolean r8 = r5 instanceof p291o1.AbstractC5575m
            if (r8 == 0) goto Lbc
            r8 = r5
            o1.m r8 = (p291o1.AbstractC5575m) r8
            O0.i$c r8 = r8.f66782M
            r9 = 0
            r10 = r9
        L95:
            if (r8 == 0) goto Lb9
            int r11 = r8.f14369c
            r11 = r11 & r6
            if (r11 == 0) goto Lb6
            int r10 = r10 + 1
            if (r10 != r3) goto La2
            r5 = r8
            goto Lb6
        La2:
            if (r7 != 0) goto Lad
            B0.c r7 = new B0.c
            r11 = 16
            O0.i$c[] r11 = new O0.i.c[r11]
            r7.<init>(r9, r11)
        Lad:
            if (r5 == 0) goto Lb3
            r7.e(r5)
            r5 = r15
        Lb3:
            r7.e(r8)
        Lb6:
            O0.i$c r8 = r8.f14372f
            goto L95
        Lb9:
            if (r10 != r3) goto Lbc
            goto L65
        Lbc:
            O0.i$c r5 = p291o1.C5571k.b(r7)
            goto L65
        Lc1:
            O0.i$c r2 = r2.f14371e
            goto L5c
        Lc4:
            o1.E r4 = r4.H()
            if (r4 == 0) goto Ld2
            o1.b0 r2 = r4.f66494i0
            if (r2 == 0) goto Ld2
            o1.I0 r2 = r2.f66679e
            goto L4f
        Ld2:
            r2 = r15
            goto L4f
        Ld5:
            h1.g r15 = (p154h1.g) r15
        Ld7:
            if (r15 == 0) goto Le7
            r0.f59017c = r3
            java.lang.Object r15 = r15.F1(r13, r0)
            if (r15 != r1) goto Le2
            return r1
        Le2:
            O1.s r15 = (O1.s) r15
            long r12 = r15.f14413a
            goto Le9
        Le7:
            r12 = 0
        Le9:
            O1.s r14 = new O1.s
            r14.<init>(r12)
            return r14
    }

    public final Nj.G c() {
            r1 = this;
            kotlin.jvm.internal.n r1 = r1.f59009c
            java.lang.Object r1 = r1.invoke()
            Nj.G r1 = (Nj.G) r1
            if (r1 == 0) goto Lb
            return r1
        Lb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first."
            r1.<init>(r0)
            throw r1
    }
}

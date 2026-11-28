package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Si.f f77038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p020ai.t f77039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final tj.c.k f77040c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ei.g0 f77041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Si.a f77042b;

        public a(Ei.g0 r2, Si.a r3) {
                r1 = this;
                java.lang.String r0 = "typeParameter"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "typeAttr"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.f77041a = r2
                r1.f77042b = r3
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                boolean r0 = r4 instanceof uj.c0.a
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                uj.c0$a r4 = (uj.c0.a) r4
                Ei.g0 r0 = r4.f77041a
                Ei.g0 r2 = r3.f77041a
                boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
                if (r0 == 0) goto L1e
                Si.a r4 = r4.f77042b
                Si.a r3 = r3.f77042b
                boolean r3 = kotlin.jvm.internal.l.c(r4, r3)
                if (r3 == 0) goto L1e
                r3 = 1
                return r3
            L1e:
                return r1
        }

        public final int hashCode() {
                r2 = this;
                Ei.g0 r0 = r2.f77041a
                int r0 = r0.hashCode()
                int r1 = r0 * 31
                Si.a r2 = r2.f77042b
                int r2 = r2.hashCode()
                int r2 = r2 + r1
                int r2 = r2 + r0
                return r2
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "DataToEraseUpperBound(typeParameter="
                r0.<init>(r1)
                Ei.g0 r1 = r2.f77041a
                r0.append(r1)
                java.lang.String r1 = ", typeAttr="
                r0.append(r1)
                Si.a r2 = r2.f77042b
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public c0(Si.f r3) {
            r2 = this;
            r2.<init>()
            r2.f77038a = r3
            tj.c r3 = new tj.c
            java.lang.String r0 = "Type parameter upper bound erasure results"
            r3.<init>(r0)
            uj.b0 r0 = new uj.b0
            r1 = 0
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f77039b = r0
            Vi.U r0 = new Vi.U
            r1 = 1
            r0.<init>(r2, r1)
            tj.c$k r3 = r3.e(r0)
            r2.f77040c = r3
            return
    }

    public final p426uj.o0 a(Si.a r1) {
            r0 = this;
            uj.H r1 = r1.f20660g
            if (r1 == 0) goto Lc
            uj.o0 r1 = D1.c.v(r1)
            if (r1 != 0) goto Lb
            goto Lc
        Lb:
            return r1
        Lc:
            ai.t r0 = r0.f77039b
            java.lang.Object r0 = r0.getValue()
            wj.i r0 = (wj.i) r0
            return r0
    }

    public final p426uj.AbstractC6333z b(Ei.g0 r2, Si.a r3) {
            r1 = this;
            java.lang.String r0 = "typeParameter"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "typeAttr"
            kotlin.jvm.internal.l.g(r3, r0)
            uj.c0$a r0 = new uj.c0$a
            r0.<init>(r2, r3)
            tj.c$k r1 = r1.f77040c
            java.lang.Object r1 = r1.invoke(r0)
            uj.z r1 = (p426uj.AbstractC6333z) r1
            return r1
    }

    public final p064ci.i c(p426uj.k0 r17, java.util.List r18, Si.a r19) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r19
            ci.i r3 = new ci.i
            r3.<init>()
            java.util.Iterator r4 = r18.iterator()
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L206
            java.lang.Object r4 = r4.next()
            uj.z r4 = (p426uj.AbstractC6333z) r4
            uj.Y r5 = r4.n0()
            Ei.h r5 = r5.d()
            boolean r6 = r5 instanceof Ei.InterfaceC1072e
            if (r6 == 0) goto L1db
            java.util.Set r0 = r2.b()
            uj.o0 r2 = r4.K0()
            boolean r5 = r2 instanceof p426uj.AbstractC6327t
            java.lang.String r8 = "getType(...)"
            r10 = 10
            java.lang.String r11 = "getParameters(...)"
            r12 = 0
            if (r5 == 0) goto L141
            r5 = r2
            uj.t r5 = (p426uj.AbstractC6327t) r5
            uj.H r13 = r5.f77077b
            uj.Y r14 = r13.n0()
            java.util.List r14 = r14.getParameters()
            boolean r14 = r14.isEmpty()
            if (r14 != 0) goto Lbc
            uj.Y r14 = r13.n0()
            Ei.h r14 = r14.d()
            if (r14 != 0) goto L58
            goto Lbc
        L58:
            uj.Y r14 = r13.n0()
            java.util.List r14 = r14.getParameters()
            kotlin.jvm.internal.l.f(r14, r11)
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.ArrayList r15 = new java.util.ArrayList
            int r9 = p042bi.p.A(r14, r10)
            r15.<init>(r9)
            java.util.Iterator r9 = r14.iterator()
        L72:
            boolean r14 = r9.hasNext()
            if (r14 == 0) goto Lb7
            java.lang.Object r14 = r9.next()
            Ei.g0 r14 = (Ei.g0) r14
            java.util.List r7 = r4.y()
            int r10 = r14.getIndex()
            java.lang.Object r7 = p042bi.v.e0(r10, r7)
            uj.d0 r7 = (p426uj.d0) r7
            if (r0 == 0) goto L96
            boolean r10 = r0.contains(r14)
            if (r10 == 0) goto L96
            r10 = 1
            goto L97
        L96:
            r10 = 0
        L97:
            if (r7 == 0) goto Lac
            if (r10 != 0) goto Lac
            uj.g0 r10 = r1.g()
            uj.z r6 = r7.getType()
            kotlin.jvm.internal.l.f(r6, r8)
            uj.d0 r6 = r10.d(r6)
            if (r6 != 0) goto Lb1
        Lac:
            uj.O r7 = new uj.O
            r7.<init>(r14)
        Lb1:
            r15.add(r7)
            r10 = 10
            goto L72
        Lb7:
            r6 = 2
            uj.H r13 = p426uj.i0.d(r13, r15, r12, r6)
        Lbc:
            uj.H r5 = r5.f77078c
            uj.Y r6 = r5.n0()
            java.util.List r6 = r6.getParameters()
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L13b
            uj.Y r6 = r5.n0()
            Ei.h r6 = r6.d()
            if (r6 != 0) goto Ld7
            goto L13b
        Ld7:
            uj.Y r6 = r5.n0()
            java.util.List r6 = r6.getParameters()
            kotlin.jvm.internal.l.f(r6, r11)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r7 = new java.util.ArrayList
            r9 = 10
            int r9 = p042bi.p.A(r6, r9)
            r7.<init>(r9)
            java.util.Iterator r6 = r6.iterator()
        Lf3:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L136
            java.lang.Object r9 = r6.next()
            Ei.g0 r9 = (Ei.g0) r9
            java.util.List r10 = r4.y()
            int r11 = r9.getIndex()
            java.lang.Object r10 = p042bi.v.e0(r11, r10)
            uj.d0 r10 = (p426uj.d0) r10
            if (r0 == 0) goto L117
            boolean r11 = r0.contains(r9)
            if (r11 == 0) goto L117
            r11 = 1
            goto L118
        L117:
            r11 = 0
        L118:
            if (r10 == 0) goto L12d
            if (r11 != 0) goto L12d
            uj.g0 r11 = r1.g()
            uj.z r14 = r10.getType()
            kotlin.jvm.internal.l.f(r14, r8)
            uj.d0 r11 = r11.d(r14)
            if (r11 != 0) goto L132
        L12d:
            uj.O r10 = new uj.O
            r10.<init>(r9)
        L132:
            r7.add(r10)
            goto Lf3
        L136:
            r9 = 2
            uj.H r5 = p426uj.i0.d(r5, r7, r12, r9)
        L13b:
            uj.o0 r0 = p426uj.C.a(r13, r5)
            goto L1c7
        L141:
            boolean r5 = r2 instanceof p426uj.H
            if (r5 == 0) goto L1d5
            r5 = r2
            uj.H r5 = (p426uj.H) r5
            uj.Y r6 = r5.n0()
            java.util.List r6 = r6.getParameters()
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L1c6
            uj.Y r6 = r5.n0()
            Ei.h r6 = r6.d()
            if (r6 != 0) goto L161
            goto L1c6
        L161:
            uj.Y r6 = r5.n0()
            java.util.List r6 = r6.getParameters()
            kotlin.jvm.internal.l.f(r6, r11)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r7 = new java.util.ArrayList
            r9 = 10
            int r9 = p042bi.p.A(r6, r9)
            r7.<init>(r9)
            java.util.Iterator r6 = r6.iterator()
        L17d:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L1c0
            java.lang.Object r9 = r6.next()
            Ei.g0 r9 = (Ei.g0) r9
            java.util.List r10 = r4.y()
            int r11 = r9.getIndex()
            java.lang.Object r10 = p042bi.v.e0(r11, r10)
            uj.d0 r10 = (p426uj.d0) r10
            if (r0 == 0) goto L1a1
            boolean r11 = r0.contains(r9)
            if (r11 == 0) goto L1a1
            r11 = 1
            goto L1a2
        L1a1:
            r11 = 0
        L1a2:
            if (r10 == 0) goto L1b7
            if (r11 != 0) goto L1b7
            uj.g0 r11 = r1.g()
            uj.z r13 = r10.getType()
            kotlin.jvm.internal.l.f(r13, r8)
            uj.d0 r11 = r11.d(r13)
            if (r11 != 0) goto L1bc
        L1b7:
            uj.O r10 = new uj.O
            r10.<init>(r9)
        L1bc:
            r7.add(r10)
            goto L17d
        L1c0:
            r9 = 2
            uj.H r0 = p426uj.i0.d(r5, r7, r12, r9)
            goto L1c7
        L1c6:
            r0 = r5
        L1c7:
            uj.o0 r0 = P0.o.m(r0, r2)
            uj.p0 r2 = p426uj.p0.OUT_VARIANCE
            uj.z r0 = r1.h(r0, r2)
            r3.add(r0)
            goto L206
        L1d5:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L1db:
            boolean r4 = r5 instanceof Ei.g0
            if (r4 == 0) goto L206
            java.util.Set r4 = r2.b()
            if (r4 == 0) goto L1f4
            boolean r4 = r4.contains(r5)
            r6 = 1
            if (r4 != r6) goto L1f4
            uj.o0 r0 = r0.a(r2)
            r3.add(r0)
            goto L206
        L1f4:
            Ei.g0 r5 = (Ei.g0) r5
            java.util.List r4 = r5.getUpperBounds()
            java.lang.String r5 = "getUpperBounds(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            ci.i r0 = r0.c(r1, r4, r2)
            r3.addAll(r0)
        L206:
            ci.i r0 = G.b.e(r3)
            return r0
    }
}

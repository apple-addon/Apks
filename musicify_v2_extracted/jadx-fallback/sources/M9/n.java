package M9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@O4.S.b("fragment")
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"LM9/n;", "Landroidx/navigation/fragment/FragmentNavigator;", "a", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n extends androidx.navigation.fragment.FragmentNavigator {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final android.content.Context f12353i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.fragment.app.G f12354j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f12355k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements O4.S.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final M9.n.b f12356a;

        public a() {
                r1 = this;
                M9.n$b r0 = M9.n.b.REPLACE
                r1.<init>(r0)
                return
        }

        public a(M9.n.b r2) {
                r1 = this;
                java.lang.String r0 = "txStrategy"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f12356a = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof M9.n.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                M9.n$a r4 = (M9.n.a) r4
                M9.n$b r3 = r3.f12356a
                M9.n$b r4 = r4.f12356a
                if (r3 == r4) goto L13
                return r2
            L13:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                M9.n$b r0 = r0.f12356a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Extras(txStrategy="
                r0.<init>(r1)
                M9.n$b r2 = r2.f12356a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<M9.n.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ M9.n.b[] $VALUES = null;
        public static final M9.n.b ADD = null;
        public static final M9.n.b REPLACE = null;

        static {
                M9.n$b r0 = new M9.n$b
                java.lang.String r1 = "ADD"
                r2 = 0
                r0.<init>(r1, r2)
                M9.n.b.ADD = r0
                M9.n$b r1 = new M9.n$b
                java.lang.String r2 = "REPLACE"
                r3 = 1
                r1.<init>(r2, r3)
                M9.n.b.REPLACE = r1
                M9.n$b[] r0 = new M9.n.b[]{r0, r1}
                M9.n.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                M9.n.b.$ENTRIES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static M9.n.b valueOf(java.lang.String r1) {
                java.lang.Class<M9.n$b> r0 = M9.n.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                M9.n$b r1 = (M9.n.b) r1
                return r1
        }

        public static M9.n.b[] values() {
                M9.n$b[] r0 = M9.n.b.$VALUES
                java.lang.Object r0 = r0.clone()
                M9.n$b[] r0 = (M9.n.b[]) r0
                return r0
        }
    }

    public n(android.content.Context r2, androidx.fragment.app.G r3) {
            r1 = this;
            r0 = 2131363892(0x7f0a0834, float:1.8347606E38)
            r1.<init>(r2, r3, r0)
            r1.f12353i = r2
            r1.f12354j = r3
            r1.f12355k = r0
            return
    }

    public static void o(M9.n r7, java.lang.String r8) {
            r7.getClass()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<androidx.navigation.fragment.FragmentNavigator> r1 = androidx.navigation.fragment.FragmentNavigator.class
            vi.d r0 = r0.b(r1)
            yi.y r0 = (p503yi.C6951y) r0
            java.lang.Object r0 = r0.f85800c
            java.lang.Object r0 = r0.getValue()
            yi.y$a r0 = (p503yi.C6951y.a) r0
            java.util.Collection r0 = r0.a()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L24:
            boolean r2 = r0.hasNext()
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L49
            java.lang.Object r2 = r0.next()
            r5 = r2
            yi.p r5 = (p503yi.AbstractC6943p) r5
            Ei.b r6 = r5.r()
            Ei.X r6 = r6.O()
            if (r6 == 0) goto L3e
            goto L3f
        L3e:
            r3 = r4
        L3f:
            if (r3 != 0) goto L24
            boolean r3 = r5 instanceof p445vi.g
            if (r3 == 0) goto L24
            r1.add(r2)
            goto L24
        L49:
            java.util.Iterator r0 = r1.iterator()
        L4d:
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 == 0) goto L68
            java.lang.Object r1 = r0.next()
            r5 = r1
            vi.g r5 = (p445vi.g) r5
            java.lang.String r5 = r5.getName()
            java.lang.String r6 = "addPendingOps"
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 == 0) goto L4d
            goto L69
        L68:
            r1 = r2
        L69:
            vi.g r1 = (p445vi.g) r1
            if (r1 == 0) goto L71
            p483xi.a.b(r1)
            goto L72
        L71:
            r1 = r2
        L72:
            if (r1 == 0) goto L87
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r3)
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r8, r0, r2}
            java.lang.Object r2 = r1.call(r7)
            java.util.Objects.toString(r2)
        L87:
            if (r2 != 0) goto L8e
            java.lang.ReflectiveOperationException r7 = new java.lang.ReflectiveOperationException
            r7.<init>()
        L8e:
            return
    }

    @Override // androidx.navigation.fragment.FragmentNavigator, O4.S
    public final void d(java.util.List<O4.C1808s> r17, O4.L r18, O4.S.a r19) {
            r16 = this;
            r0 = r16
            r1 = r18
            r2 = r19
            boolean r3 = r2 instanceof M9.n.a
            if (r3 == 0) goto L1df
            r3 = r2
            M9.n$a r3 = (M9.n.a) r3
            M9.n$b r4 = r3.f12356a
            M9.n$b r5 = M9.n.b.REPLACE
            if (r4 != r5) goto L15
            goto L1df
        L15:
            androidx.fragment.app.G r4 = r0.f12354j
            boolean r5 = r4.Q()
            if (r5 == 0) goto L1f
            goto L1de
        L1f:
            java.util.Iterator r5 = r17.iterator()
        L23:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L1de
            java.lang.Object r6 = r5.next()
            O4.s r6 = (O4.C1808s) r6
            O4.U r7 = r0.b()
            Qj.l0 r7 = r7.f14702e
            Qj.j0 r7 = r7.f16135a
            java.lang.Object r7 = r7.getValue()
            java.util.List r7 = (java.util.List) r7
            boolean r7 = r7.isEmpty()
            r8 = 1
            r10 = 0
            if (r1 == 0) goto L103
            if (r7 != 0) goto L103
            boolean r11 = r1.f14650b
            if (r11 == 0) goto L103
            kotlin.jvm.internal.H r11 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<androidx.navigation.fragment.FragmentNavigator> r12 = androidx.navigation.fragment.FragmentNavigator.class
            vi.d r11 = r11.b(r12)
            yi.y r11 = (p503yi.C6951y) r11
            java.lang.Object r11 = r11.f85800c
            java.lang.Object r11 = r11.getValue()
            yi.y$a r11 = (p503yi.C6951y.a) r11
            r11.getClass()
            vi.l<java.lang.Object>[] r12 = p503yi.C6951y.a.f85801n
            r13 = 13
            r12 = r12[r13]
            yi.j0$a r11 = r11.l
            java.lang.Object r11 = r11.invoke()
            java.lang.String r12 = "getValue(...)"
            kotlin.jvm.internal.l.f(r11, r12)
            java.util.Collection r11 = (java.util.Collection) r11
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.Iterator r11 = r11.iterator()
        L7e:
            boolean r13 = r11.hasNext()
            if (r13 == 0) goto La2
            java.lang.Object r13 = r11.next()
            r14 = r13
            yi.p r14 = (p503yi.AbstractC6943p) r14
            Ei.b r15 = r14.r()
            Ei.X r15 = r15.O()
            if (r15 == 0) goto L97
            r15 = r8
            goto L98
        L97:
            r15 = r10
        L98:
            if (r15 != 0) goto L7e
            boolean r14 = r14 instanceof p445vi.n
            if (r14 == 0) goto L7e
            r12.add(r13)
            goto L7e
        La2:
            java.util.Iterator r11 = r12.iterator()
        La6:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto Lc0
            java.lang.Object r12 = r11.next()
            r13 = r12
            vi.n r13 = (p445vi.n) r13
            java.lang.String r13 = r13.getName()
            java.lang.String r14 = "savedIds"
            boolean r13 = kotlin.jvm.internal.l.c(r13, r14)
            if (r13 == 0) goto La6
            goto Lc1
        Lc0:
            r12 = 0
        Lc1:
            vi.n r12 = (p445vi.n) r12
            if (r12 == 0) goto Lc9
            p483xi.a.b(r12)
            goto Lca
        Lc9:
            r12 = 0
        Lca:
            if (r12 == 0) goto Ld1
            java.lang.Object r11 = r12.get(r0)
            goto Ld2
        Ld1:
            r11 = 0
        Ld2:
            boolean r12 = kotlin.jvm.internal.J.g(r11)
            if (r12 == 0) goto Ldb
            java.util.Set r11 = (java.util.Set) r11
            goto Ldc
        Ldb:
            r11 = 0
        Ldc:
            if (r11 != 0) goto Le8
            java.lang.ReflectiveOperationException r11 = new java.lang.ReflectiveOperationException
            r11.<init>()
            java.util.LinkedHashSet r11 = new java.util.LinkedHashSet
            r11.<init>()
        Le8:
            java.lang.String r12 = r6.f14725f
            boolean r11 = r11.remove(r12)
            if (r11 == 0) goto L103
            androidx.fragment.app.G$s r7 = new androidx.fragment.app.G$s
            java.lang.String r8 = r6.f14725f
            r7.<init>(r4, r8)
            r4.w(r7, r10)
            O4.U r7 = r0.b()
            r7.i(r6)
            goto L23
        L103:
            O4.G r11 = r6.f14721b
            java.lang.String r12 = "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination"
            kotlin.jvm.internal.l.e(r11, r12)
            androidx.navigation.fragment.FragmentNavigator$a r11 = (androidx.navigation.fragment.FragmentNavigator.a) r11
            R4.c r12 = r6.f14727h
            android.os.Bundle r12 = r12.a()
            java.lang.String r11 = r11.u()
            char r13 = r11.charAt(r10)
            r14 = 46
            android.content.Context r15 = r0.f12353i
            if (r13 != r14) goto L128
            java.lang.String r13 = r15.getPackageName()
            java.lang.String r11 = A.c.d(r13, r11)
        L128:
            androidx.fragment.app.x r13 = r4.K()
            r15.getClassLoader()
            androidx.fragment.app.o r11 = r13.a(r11)
            java.lang.String r13 = "instantiate(...)"
            kotlin.jvm.internal.l.f(r11, r13)
            r11.setArguments(r12)
            androidx.fragment.app.a r12 = new androidx.fragment.app.a
            r12.<init>(r4)
            r13 = -1
            if (r1 == 0) goto L146
            int r14 = r1.f14654f
            goto L147
        L146:
            r14 = r13
        L147:
            if (r1 == 0) goto L14c
            int r15 = r1.f14655g
            goto L14d
        L14c:
            r15 = r13
        L14d:
            r17 = 0
            if (r1 == 0) goto L154
            int r9 = r1.f14656h
            goto L155
        L154:
            r9 = r13
        L155:
            if (r1 == 0) goto L15a
            int r10 = r1.f14657i
            goto L15b
        L15a:
            r10 = r13
        L15b:
            if (r14 != r13) goto L163
            if (r15 != r13) goto L163
            if (r9 != r13) goto L163
            if (r10 == r13) goto L17b
        L163:
            if (r14 == r13) goto L166
            goto L167
        L166:
            r14 = 0
        L167:
            if (r15 == r13) goto L16a
            goto L16b
        L16a:
            r15 = 0
        L16b:
            if (r9 == r13) goto L16e
            goto L16f
        L16e:
            r9 = 0
        L16f:
            if (r10 == r13) goto L172
            goto L173
        L172:
            r10 = 0
        L173:
            r12.f30980b = r14
            r12.f30981c = r15
            r12.f30982d = r9
            r12.f30983e = r10
        L17b:
            java.lang.String r9 = r6.f14725f
            int r10 = r0.f12355k
            if (r2 == 0) goto L195
            M9.n$b r13 = r3.f12356a
            M9.n$b r14 = M9.n.b.REPLACE
            if (r13 != r14) goto L188
            goto L195
        L188:
            androidx.fragment.app.o r13 = r4.f30903y
            if (r13 == 0) goto L191
            androidx.lifecycle.u$b r14 = androidx.lifecycle.AbstractC2922u.b.STARTED
            r12.n(r13, r14)
        L191:
            r12.d(r10, r11, r9, r8)
            goto L198
        L195:
            r12.e(r10, r11, r9)
        L198:
            r12.o(r11)
            r12.f30993p = r8
            if (r7 != 0) goto L1c0
            O4.U r7 = r0.b()
            Qj.l0 r7 = r7.f14702e
            Qj.j0 r7 = r7.f16135a
            java.lang.Object r7 = r7.getValue()
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r7 = p042bi.v.m0(r7)
            O4.s r7 = (O4.C1808s) r7
            if (r7 == 0) goto L1ba
            java.lang.String r7 = r7.f14725f
            o(r0, r7)
        L1ba:
            o(r0, r9)
            r12.c(r9)
        L1c0:
            boolean r7 = r2 instanceof androidx.navigation.fragment.FragmentNavigator.b
            if (r7 != 0) goto L1d4
            r7 = 0
            r12.h(r7)
            r6.toString()
            O4.U r7 = r0.b()
            r7.i(r6)
            goto L23
        L1d4:
            r0 = r2
            androidx.navigation.fragment.FragmentNavigator$b r0 = (androidx.navigation.fragment.FragmentNavigator.b) r0
            r0.getClass()
            p042bi.H.z(r17)
            throw r17
        L1de:
            return
        L1df:
            super.d(r17, r18, r19)
            return
    }
}

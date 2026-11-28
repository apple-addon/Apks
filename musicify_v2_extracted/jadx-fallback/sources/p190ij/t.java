package p190ij;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends p190ij.g<ij.t.a> {

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: ij.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0711a extends ij.t.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final p426uj.AbstractC6333z f59914a;

            public C0711a(p426uj.AbstractC6333z r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f59914a = r1
                    return
            }

            public final boolean equals(java.lang.Object r4) {
                    r3 = this;
                    r0 = 1
                    if (r3 != r4) goto L4
                    return r0
                L4:
                    boolean r1 = r4 instanceof ij.t.a.C0711a
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    ij.t$a$a r4 = (ij.t.a.C0711a) r4
                    uj.z r3 = r3.f59914a
                    uj.z r4 = r4.f59914a
                    boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                    if (r3 != 0) goto L17
                    return r2
                L17:
                    return r0
            }

            public final int hashCode() {
                    r0 = this;
                    uj.z r0 = r0.f59914a
                    int r0 = r0.hashCode()
                    return r0
            }

            public final java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "LocalClass(type="
                    r0.<init>(r1)
                    uj.z r2 = r2.f59914a
                    r0.append(r2)
                    r2 = 41
                    r0.append(r2)
                    java.lang.String r2 = r0.toString()
                    return r2
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends ij.t.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final p190ij.f f59915a;

            public b(p190ij.f r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f59915a = r1
                    return
            }

            public final boolean equals(java.lang.Object r4) {
                    r3 = this;
                    r0 = 1
                    if (r3 != r4) goto L4
                    return r0
                L4:
                    boolean r1 = r4 instanceof ij.t.a.b
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    ij.t$a$b r4 = (ij.t.a.b) r4
                    ij.f r3 = r3.f59915a
                    ij.f r4 = r4.f59915a
                    boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                    if (r3 != 0) goto L17
                    return r2
                L17:
                    return r0
            }

            public final int hashCode() {
                    r0 = this;
                    ij.f r0 = r0.f59915a
                    int r0 = r0.hashCode()
                    return r0
            }

            public final java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "NormalClass(value="
                    r0.<init>(r1)
                    ij.f r2 = r2.f59915a
                    r0.append(r2)
                    r2 = 41
                    r0.append(r2)
                    java.lang.String r2 = r0.toString()
                    return r2
            }
        }

        public a() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    public t(p087dj.b r2, int r3) {
            r1 = this;
            ij.f r0 = new ij.f
            r0.<init>(r2, r3)
            ij.t$a$b r2 = new ij.t$a$b
            r2.<init>(r0)
            r1.<init>(r2)
            return
    }

    @Override // p190ij.g
    public final p426uj.AbstractC6333z a(Ei.D r8) {
            r7 = this;
            java.lang.String r0 = "module"
            kotlin.jvm.internal.l.g(r8, r0)
            uj.W$a r0 = p426uj.W.f77019b
            r0.getClass()
            uj.W r0 = p426uj.W.f77020c
            Bi.m r1 = r8.j()
            r1.getClass()
            dj.d r2 = Bi.s.a.f1509Q
            dj.c r2 = r2.g()
            Ei.e r1 = r1.j(r2)
            uj.f0 r2 = new uj.f0
            T r7 = r7.f59905a
            r3 = r7
            ij.t$a r3 = (ij.t.a) r3
            boolean r4 = r3 instanceof ij.t.a.C0711a
            if (r4 == 0) goto L2d
            ij.t$a$a r7 = (ij.t.a.C0711a) r7
            uj.z r7 = r7.f59914a
            goto L70
        L2d:
            boolean r3 = r3 instanceof ij.t.a.b
            if (r3 == 0) goto L7c
            ij.t$a$b r7 = (ij.t.a.b) r7
            ij.f r7 = r7.f59915a
            dj.b r3 = r7.f59903a
            Ei.e r4 = Ei.C1087u.a(r8, r3)
            int r7 = r7.f59904b
            if (r4 != 0) goto L52
            wj.k r8 = wj.k.UNRESOLVED_KCLASS_CONSTANT_VALUE
            java.lang.String r3 = r3.toString()
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String[] r7 = new java.lang.String[]{r3, r7}
            wj.i r7 = wj.l.c(r8, r7)
            goto L70
        L52:
            uj.H r3 = r4.m()
            java.lang.String r4 = "getDefaultType(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            uj.o0 r3 = D1.c.v(r3)
            r4 = 0
        L60:
            if (r4 >= r7) goto L6f
            Bi.m r5 = r8.j()
            uj.p0 r6 = p426uj.p0.INVARIANT
            uj.H r3 = r5.i(r6, r3)
            int r4 = r4 + 1
            goto L60
        L6f:
            r7 = r3
        L70:
            r2.<init>(r7)
            java.util.List r7 = Bd.c.l(r2)
            uj.H r7 = p426uj.C.b(r0, r1, r7)
            return r7
        L7c:
            ai.n r7 = new ai.n
            r7.<init>()
            throw r7
    }
}

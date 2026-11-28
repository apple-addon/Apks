package Bd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class c implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1241a;

    public /* synthetic */ c(int r1) {
            r0 = this;
            r0.f1241a = r1
            r0.<init>()
            return
    }

    public static final K.M b(long r2, float r4) {
            K.M r0 = new K.M
            V0.i0 r1 = new V0.i0
            r1.<init>(r2)
            r0.<init>(r4, r1)
            return r0
    }

    public static final long c(long r6) {
            r0 = 3
            float[] r0 = new float[r0]
            r1 = 0
            r2 = 0
            r0[r1] = r2
            r3 = 1
            r0[r3] = r2
            r4 = 2
            r0[r4] = r2
            int r6 = F3.m.L(r6)
            java.lang.ThreadLocal<double[]> r7 = p272n2.a.f65668a
            m2.j r7 = p253m2.j.f65067k
            r5 = 0
            p253m2.a.b(r6, r7, r5, r0)
            float r6 = p253m2.b.b(r6)
            r0[r4] = r6
            r7 = 1112014848(0x42480000, float:50.0)
            int r7 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r7 <= 0) goto L28
            r7 = 1084227584(0x40a00000, float:5.0)
            goto L2a
        L28:
            r7 = -1054867456(0xffffffffc1200000, float:-10.0)
        L2a:
            float r6 = r6 + r7
            r7 = 1120403456(0x42c80000, float:100.0)
            float r6 = p425ui.j.g(r6, r2, r7)
            r7 = r0[r1]
            r0 = r0[r3]
            int r6 = p253m2.a.d(r7, r0, r6)
            long r6 = F3.m.c(r6)
            return r6
    }

    public static p064ci.b d(p064ci.b r1) {
            r1.s()
            r0 = 1
            r1.f37304c = r0
            int r0 = r1.f37303b
            if (r0 <= 0) goto Lb
            return r1
        Lb:
            ci.b r1 = p064ci.b.f37301d
            return r1
    }

    public static float e(float r1, float r2, float r3) {
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 >= 0) goto L5
            return r2
        L5:
            int r2 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r2 <= 0) goto La
            return r3
        La:
            return r1
    }

    public static int f(int r0, int r1, int r2) {
            if (r0 >= r1) goto L3
            return r1
        L3:
            if (r0 <= r2) goto L6
            return r2
        L6:
            return r0
    }

    public static final void g(java.io.Closeable r0, java.lang.Throwable r1) {
            if (r0 == 0) goto L10
            if (r1 != 0) goto L8
            r0.close()
            return
        L8:
            r0.close()     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r0 = move-exception
            L0.a.g(r1, r0)
        L10:
            return
    }

    public static final java.lang.String h(Ei.InterfaceC1072e r3, Wi.C r4) {
            java.lang.String r0 = "klass"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "typeMappingConfiguration"
            kotlin.jvm.internal.l.g(r4, r0)
            r4.getClass()
            java.lang.String r0 = "classDescriptor"
            kotlin.jvm.internal.l.g(r3, r0)
            Ei.k r0 = r3.d()
            java.lang.String r1 = "getContainingDeclaration(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            dj.f r1 = r3.getName()
            if (r1 == 0) goto L28
            dj.f r2 = p087dj.h.f56909a
            boolean r2 = r1.f56906b
            if (r2 != 0) goto L28
            goto L2a
        L28:
            dj.f r1 = p087dj.h.f56911c
        L2a:
            java.lang.String r1 = r1.g()
            boolean r2 = r0 instanceof Ei.I
            if (r2 == 0) goto L60
            Ei.I r0 = (Ei.I) r0
            dj.c r3 = r0.c()
            dj.d r4 = r3.f56897a
            boolean r4 = r4.c()
            if (r4 == 0) goto L41
            return r1
        L41:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            dj.d r3 = r3.f56897a
            java.lang.String r3 = r3.f56900a
            r0 = 46
            r2 = 47
            java.lang.String r3 = Gj.w.C(r3, r0, r2)
            r4.append(r3)
            r4.append(r2)
            r4.append(r1)
            java.lang.String r3 = r4.toString()
            return r3
        L60:
            boolean r2 = r0 instanceof Ei.InterfaceC1072e
            if (r2 == 0) goto L68
            r2 = r0
            Ei.e r2 = (Ei.InterfaceC1072e) r2
            goto L69
        L68:
            r2 = 0
        L69:
            if (r2 == 0) goto L84
            java.lang.String r3 = h(r2, r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            r3 = 36
            r4.append(r3)
            r4.append(r1)
            java.lang.String r3 = r4.toString()
            return r3
        L84:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected container: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = " for "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r4.<init>(r3)
            throw r4
    }

    public static p064ci.b i() {
            ci.b r0 = new ci.b
            r1 = 10
            r0.<init>(r1)
            return r0
    }

    public static Bd.b j(java.lang.Object r3) {
            int r0 = java.lang.reflect.Array.getLength(r3)
            java.lang.Class r1 = r3.getClass()
            Bd.b r2 = new Bd.b
            r2.<init>(r0, r1, r3)
            return r2
    }

    public static java.lang.String k(java.lang.String r10, java.lang.Object... r11) {
            java.lang.String r10 = java.lang.String.valueOf(r10)
            r0 = 0
            r1 = r0
        L6:
            int r2 = r11.length
            if (r1 >= r2) goto L9e
            r2 = r11[r1]
            if (r2 != 0) goto L11
            java.lang.String r2 = "null"
            goto L98
        L11:
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L17
            goto L98
        L17:
            r3 = move-exception
            java.lang.Class r4 = r2.getClass()
            java.lang.String r4 = r4.getName()
            int r2 = java.lang.System.identityHashCode(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r2)
            int r5 = r4.length()
            int r5 = r5 + 1
            int r5 = A.c.c(r5, r2)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r5)
            r6.append(r4)
            r4 = 64
            r6.append(r4)
            r6.append(r2)
            java.lang.String r2 = r6.toString()
            java.lang.String r4 = "com.google.common.base.Strings"
            java.util.logging.Logger r4 = java.util.logging.Logger.getLogger(r4)
            java.util.logging.Level r5 = java.util.logging.Level.WARNING
            java.lang.String r6 = java.lang.String.valueOf(r2)
            int r7 = r6.length()
            java.lang.String r8 = "Exception during lenientFormat for "
            if (r7 == 0) goto L5f
            java.lang.String r6 = r8.concat(r6)
            goto L64
        L5f:
            java.lang.String r6 = new java.lang.String
            r6.<init>(r8)
        L64:
            r4.log(r5, r6, r3)
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getName()
            r4 = 9
            int r4 = A.c.c(r4, r2)
            int r5 = r3.length()
            int r5 = r5 + r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r5)
            java.lang.String r5 = "<"
            r4.append(r5)
            r4.append(r2)
            java.lang.String r2 = " threw "
            r4.append(r2)
            r4.append(r3)
            java.lang.String r2 = ">"
            r4.append(r2)
            java.lang.String r2 = r4.toString()
        L98:
            r11[r1] = r2
            int r1 = r1 + 1
            goto L6
        L9e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r2 = r10.length()
            int r3 = r11.length
            int r3 = r3 * 16
            int r3 = r3 + r2
            r1.<init>(r3)
            r2 = r0
        Lac:
            int r3 = r11.length
            if (r0 >= r3) goto Lc9
            java.lang.String r3 = "%s"
            int r3 = r10.indexOf(r3, r2)
            r4 = -1
            if (r3 != r4) goto Lb9
            goto Lc9
        Lb9:
            r1.append(r10, r2, r3)
            int r2 = r0 + 1
            r0 = r11[r0]
            r1.append(r0)
            int r0 = r3 + 2
            r9 = r2
            r2 = r0
            r0 = r9
            goto Lac
        Lc9:
            int r3 = r10.length()
            r1.append(r10, r2, r3)
            int r10 = r11.length
            if (r0 >= r10) goto Lf5
            java.lang.String r10 = " ["
            r1.append(r10)
            int r10 = r0 + 1
            r0 = r11[r0]
            r1.append(r0)
        Ldf:
            int r0 = r11.length
            if (r10 >= r0) goto Lf0
            java.lang.String r0 = ", "
            r1.append(r0)
            int r0 = r10 + 1
            r10 = r11[r10]
            r1.append(r10)
            r10 = r0
            goto Ldf
        Lf0:
            r10 = 93
            r1.append(r10)
        Lf5:
            java.lang.String r10 = r1.toString()
            return r10
    }

    public static java.util.List l(java.lang.Object r1) {
            java.util.List r1 = java.util.Collections.singletonList(r1)
            java.lang.String r0 = "singletonList(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public static final java.lang.Object m(p426uj.AbstractC6333z r21, Wi.D r22, p308oi.q r23) {
            r0 = r21
            r1 = r22
            r2 = r23
            r3 = 1
            r4 = 0
            java.lang.String r5 = ", "
            java.lang.String r6 = "ClassicTypeSystemContext couldn't handle: "
            java.lang.String r7 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            java.lang.String r8 = "$receiver"
            Wi.C r9 = Wi.C.f25069a
            java.lang.String r10 = "kotlinType"
            kotlin.jvm.internal.l.g(r0, r10)
            java.lang.String r10 = "writeGenericType"
            kotlin.jvm.internal.l.g(r2, r10)
            boolean r10 = Bi.i.i(r0)
            r11 = 0
            java.lang.String r12 = "getType(...)"
            if (r10 == 0) goto Lb6
            Hi.O r3 = Bi.t.f1547a
            Bi.i.i(r0)
            Bi.m r13 = D1.c.m(r0)
            Fi.g r14 = r0.getAnnotations()
            uj.z r15 = Bi.i.f(r0)
            java.util.List r16 = Bi.i.d(r0)
            java.util.List r3 = Bi.i.g(r0)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 10
            int r6 = p042bi.p.A(r3, r6)
            r5.<init>(r6)
            java.util.Iterator r3 = r3.iterator()
        L4f:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L63
            java.lang.Object r6 = r3.next()
            uj.d0 r6 = (p426uj.d0) r6
            uj.z r6 = r6.getType()
            r5.add(r6)
            goto L4f
        L63:
            uj.W$a r3 = p426uj.W.f77019b
            r3.getClass()
            uj.W r3 = p426uj.W.f77020c
            Hi.O r6 = Bi.t.f1547a
            uj.Y r6 = r6.i()
            Bi.i.h(r0)
            java.util.List r7 = r0.y()
            java.lang.Object r7 = p042bi.v.l0(r7)
            uj.d0 r7 = (p426uj.d0) r7
            uj.z r7 = r7.getType()
            kotlin.jvm.internal.l.f(r7, r12)
            uj.f0 r7 = D1.c.d(r7)
            java.util.List r7 = l(r7)
            uj.H r3 = p426uj.C.c(r3, r6, r7, r4, r11)
            java.util.ArrayList r17 = p042bi.v.v0(r3, r5)
            Bi.m r3 = D1.c.m(r0)
            uj.H r3 = r3.p()
            java.lang.String r4 = "getNullableAnyType(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            r19 = 0
            r18 = r3
            uj.H r3 = Bi.i.b(r13, r14, r15, r16, r17, r18, r19)
            boolean r0 = r0.I0()
            uj.H r0 = r3.O0(r0)
            java.lang.Object r0 = m(r0, r1, r2)
            return r0
        Lb6:
            uj.H r10 = vj.b.a.h(r0)
            if (r10 != 0) goto Lcf
            uj.t r10 = vj.b.a.g(r0)
            if (r10 == 0) goto Lc8
            uj.H r10 = vj.b.a.M(r10)
            if (r10 != 0) goto Lcf
        Lc8:
            uj.H r10 = vj.b.a.h(r0)
            kotlin.jvm.internal.l.d(r10)
        Lcf:
            uj.Y r10 = vj.b.a.U(r10)
            boolean r13 = vj.b.a.x(r10)
            java.lang.String r14 = "getInternalName(...)"
            java.lang.String r15 = "["
            if (r13 != 0) goto Ldf
            goto L220
        Ldf:
            kotlin.jvm.internal.l.g(r10, r8)
            boolean r13 = r10 instanceof p426uj.Y
            if (r13 == 0) goto L43d
            r13 = r10
            uj.Y r13 = (p426uj.Y) r13
            Ei.h r13 = r13.d()
            kotlin.jvm.internal.l.e(r13, r7)
            Ei.e r13 = (Ei.InterfaceC1072e) r13
            Bi.p r13 = Bi.m.u(r13)
            if (r13 == 0) goto L15c
            int[] r5 = Wi.r.a.f25147a
            int r6 = r13.ordinal()
            r5 = r5[r6]
            switch(r5) {
                case 1: goto L11e;
                case 2: goto L11b;
                case 3: goto L118;
                case 4: goto L115;
                case 5: goto L112;
                case 6: goto L10f;
                case 7: goto L10c;
                case 8: goto L109;
                default: goto L103;
            }
        L103:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L109:
            Wi.q$c r5 = Wi.q.f25143h
            goto L120
        L10c:
            Wi.q$c r5 = Wi.q.f25142g
            goto L120
        L10f:
            Wi.q$c r5 = Wi.q.f25141f
            goto L120
        L112:
            Wi.q$c r5 = Wi.q.f25140e
            goto L120
        L115:
            Wi.q$c r5 = Wi.q.f25139d
            goto L120
        L118:
            Wi.q$c r5 = Wi.q.f25138c
            goto L120
        L11b:
            Wi.q$c r5 = Wi.q.f25137b
            goto L120
        L11e:
            Wi.q$c r5 = Wi.q.f25136a
        L120:
            boolean r6 = vj.b.a.G(r0)
            if (r6 != 0) goto L136
            dj.c r6 = Ni.B.f13467p
            java.lang.String r8 = "ENHANCED_NULLABILITY_ANNOTATION"
            kotlin.jvm.internal.l.f(r6, r8)
            boolean r6 = vj.b.a.t(r0, r6)
            if (r6 == 0) goto L134
            goto L136
        L134:
            r6 = r4
            goto L137
        L136:
            r6 = r3
        L137:
            java.lang.String r8 = "possiblyPrimitiveType"
            kotlin.jvm.internal.l.g(r5, r8)
            if (r6 == 0) goto L159
            lj.c r6 = r5.f25146i
            if (r6 == 0) goto L159
            dj.c r5 = r6.q()
            lj.b r5 = p249lj.b.b(r5)
            java.lang.String r5 = r5.d()
            kotlin.jvm.internal.l.f(r5, r14)
            Wi.q$b r6 = new Wi.q$b
            r6.<init>(r5)
            r11 = r6
            goto L220
        L159:
            r11 = r5
            goto L220
        L15c:
            kotlin.jvm.internal.l.g(r10, r8)
            boolean r13 = r10 instanceof p426uj.Y
            if (r13 == 0) goto L41e
            r13 = r10
            uj.Y r13 = (p426uj.Y) r13
            Ei.h r13 = r13.d()
            kotlin.jvm.internal.l.e(r13, r7)
            Ei.e r13 = (Ei.InterfaceC1072e) r13
            Bi.p r13 = Bi.m.s(r13)
            if (r13 == 0) goto L18f
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r15)
            lj.c r6 = p249lj.c.e(r13)
            java.lang.String r6 = r6.n()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            Wi.q r11 = Wi.r.a(r5)
            goto L220
        L18f:
            kotlin.jvm.internal.l.g(r10, r8)
            boolean r13 = r10 instanceof p426uj.Y
            if (r13 == 0) goto L3ff
            r13 = r10
            uj.Y r13 = (p426uj.Y) r13
            Ei.h r13 = r13.d()
            if (r13 == 0) goto L1a7
            boolean r13 = Bi.m.K(r13)
            if (r13 != r3) goto L1a7
            r13 = r3
            goto L1a8
        L1a7:
            r13 = r4
        L1a8:
            if (r13 == 0) goto L220
            kotlin.jvm.internal.l.g(r10, r8)
            boolean r8 = r10 instanceof p426uj.Y
            if (r8 == 0) goto L201
            uj.Y r10 = (p426uj.Y) r10
            Ei.h r5 = r10.d()
            kotlin.jvm.internal.l.e(r5, r7)
            Ei.e r5 = (Ei.InterfaceC1072e) r5
            dj.d r5 = p232kj.d.h(r5)
            java.lang.String r6 = Di.c.f2901a
            dj.b r5 = Di.c.f(r5)
            if (r5 == 0) goto L220
            boolean r6 = r1.f25077g
            if (r6 != 0) goto L1f7
            java.util.List<Di.c$a> r6 = Di.c.f2913n
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r8 = r6 instanceof java.util.Collection
            if (r8 == 0) goto L1de
            r8 = r6
            java.util.Collection r8 = (java.util.Collection) r8
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L1de
            goto L1f7
        L1de:
            java.util.Iterator r6 = r6.iterator()
        L1e2:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L1f7
            java.lang.Object r8 = r6.next()
            Di.c$a r8 = (Di.c.a) r8
            dj.b r8 = r8.f2914a
            boolean r8 = r8.equals(r5)
            if (r8 == 0) goto L1e2
            goto L220
        L1f7:
            java.lang.String r5 = p249lj.b.e(r5)
            Wi.q$b r11 = new Wi.q$b
            r11.<init>(r5)
            goto L220
        L201:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r6)
            r0.append(r10)
            r0.append(r5)
            java.lang.Class r1 = r10.getClass()
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.String r0 = J3.C1330c.c(r2, r1, r0)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L220:
            if (r11 == 0) goto L249
            boolean r3 = r1.f25071a
            if (r3 == 0) goto L245
            boolean r3 = r11 instanceof Wi.q.c
            if (r3 == 0) goto L245
            r3 = r11
            Wi.q$c r3 = (Wi.q.c) r3
            lj.c r3 = r3.f25146i
            if (r3 == 0) goto L245
            dj.c r3 = r3.q()
            lj.b r3 = p249lj.b.b(r3)
            java.lang.String r3 = r3.d()
            kotlin.jvm.internal.l.f(r3, r14)
            Wi.q$b r11 = new Wi.q$b
            r11.<init>(r3)
        L245:
            r2.invoke(r0, r11, r1)
            return r11
        L249:
            uj.Y r5 = r0.n0()
            boolean r6 = r5 instanceof p426uj.C6332y
            if (r6 == 0) goto L285
            uj.y r5 = (p426uj.C6332y) r5
            uj.z r0 = r5.f77085a
            if (r0 == 0) goto L260
            uj.o0 r0 = D1.c.v(r0)
            java.lang.Object r0 = m(r0, r1, r2)
            return r0
        L260:
            java.util.LinkedHashSet<uj.z> r1 = r5.f77086b
            java.lang.String r0 = "types"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r2 = "There should be no intersection type in existing descriptors, but found: "
            r7.<init>(r2)
            r3 = 0
            r6 = 63
            r2 = 0
            r4 = 0
            r5 = 0
            java.lang.String r1 = p042bi.v.j0(r1, r2, r3, r4, r5, r6)
            r7.append(r1)
            java.lang.String r1 = r7.toString()
            r0.<init>(r1)
            throw r0
        L285:
            Ei.h r5 = r5.d()
            if (r5 == 0) goto L3eb
            boolean r6 = wj.l.f(r5)
            if (r6 == 0) goto L29b
            Wi.q$b r0 = new Wi.q$b
            java.lang.String r1 = "error/NonExistentClass"
            r0.<init>(r1)
            Ei.e r5 = (Ei.InterfaceC1072e) r5
            return r0
        L29b:
            boolean r6 = r5 instanceof Ei.InterfaceC1072e
            boolean r8 = r1.f25073c
            if (r6 == 0) goto L31d
            boolean r10 = Bi.m.z(r0)
            if (r10 == 0) goto L31d
            java.util.List r5 = r0.y()
            int r5 = r5.size()
            if (r5 != r3) goto L315
            java.util.List r0 = r0.y()
            java.lang.Object r0 = r0.get(r4)
            uj.d0 r0 = (p426uj.d0) r0
            uj.z r4 = r0.getType()
            kotlin.jvm.internal.l.f(r4, r12)
            uj.p0 r5 = r0.c()
            uj.p0 r6 = p426uj.p0.IN_VARIANCE
            if (r5 != r6) goto L2d2
            Wi.q$b r0 = new Wi.q$b
            java.lang.String r1 = "java/lang/Object"
            r0.<init>(r1)
            goto L2fe
        L2d2:
            uj.p0 r0 = r0.c()
            java.lang.String r5 = "getProjectionKind(...)"
            kotlin.jvm.internal.l.f(r0, r5)
            if (r8 == 0) goto L2de
            goto L2f9
        L2de:
            int[] r5 = Wi.D.a.f25081a
            int r0 = r0.ordinal()
            r0 = r5[r0]
            if (r0 == r3) goto L2f5
            r3 = 2
            if (r0 == r3) goto L2f0
            Wi.D r0 = r1.f25076f
            if (r0 != 0) goto L2fa
            goto L2f9
        L2f0:
            Wi.D r0 = r1.f25079i
            if (r0 != 0) goto L2fa
            goto L2f9
        L2f5:
            Wi.D r0 = r1.f25078h
            if (r0 != 0) goto L2fa
        L2f9:
            r0 = r1
        L2fa:
            java.lang.Object r0 = m(r4, r0, r2)
        L2fe:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r15)
            Wi.q r0 = (Wi.q) r0
            java.lang.String r0 = Wi.r.b(r0)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            Wi.q r0 = Wi.r.a(r0)
            return r0
        L315:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "arrays must have one type argument"
            r0.<init>(r1)
            throw r0
        L31d:
            if (r6 == 0) goto L3a9
            boolean r3 = p151gj.j.b(r5)
            if (r3 == 0) goto L35b
            boolean r3 = r1.f25072b
            if (r3 != 0) goto L35b
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            xj.f r3 = com.apple.android.music.library3.Q0.l(r0, r3)
            uj.z r3 = (p426uj.AbstractC6333z) r3
            if (r3 == 0) goto L35b
            Wi.D r10 = new Wi.D
            Wi.D r0 = r1.f25078h
            r20 = 512(0x200, float:7.17E-43)
            boolean r11 = r1.f25071a
            r12 = 1
            boolean r13 = r1.f25073c
            boolean r14 = r1.f25074d
            boolean r15 = r1.f25075e
            Wi.D r4 = r1.f25076f
            boolean r5 = r1.f25077g
            Wi.D r1 = r1.f25079i
            r18 = r0
            r19 = r1
            r16 = r4
            r17 = r5
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            java.lang.Object r0 = m(r3, r10, r2)
            return r0
        L35b:
            if (r8 == 0) goto L372
            r3 = r5
            Ei.e r3 = (Ei.InterfaceC1072e) r3
            dj.f r4 = Bi.m.f1460e
            dj.d r4 = Bi.s.a.f1509Q
            boolean r3 = Bi.m.b(r3, r4)
            if (r3 == 0) goto L372
            Wi.q$b r3 = new Wi.q$b
            java.lang.String r4 = "java/lang/Class"
            r3.<init>(r4)
            goto L3a5
        L372:
            Ei.e r5 = (Ei.InterfaceC1072e) r5
            Ei.e r3 = r5.a()
            java.lang.String r4 = "getOriginal(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            Ei.f r3 = r5.getKind()
            Ei.f r6 = Ei.EnumC1073f.ENUM_ENTRY
            if (r3 != r6) goto L38f
            Ei.k r3 = r5.d()
            kotlin.jvm.internal.l.e(r3, r7)
            r5 = r3
            Ei.e r5 = (Ei.InterfaceC1072e) r5
        L38f:
            Ei.e r3 = r5.a()
            kotlin.jvm.internal.l.f(r3, r4)
            java.lang.String r3 = h(r3, r9)
            java.lang.String r4 = "internalName"
            kotlin.jvm.internal.l.g(r3, r4)
            Wi.q$b r4 = new Wi.q$b
            r4.<init>(r3)
            r3 = r4
        L3a5:
            r2.invoke(r0, r3, r1)
            return r3
        L3a9:
            boolean r3 = r5 instanceof Ei.g0
            if (r3 == 0) goto L3c4
            Ei.g0 r5 = (Ei.g0) r5
            uj.z r2 = D1.c.n(r5)
            boolean r0 = r0.I0()
            if (r0 == 0) goto L3bd
            uj.o0 r2 = D1.c.t(r2)
        L3bd:
            Dj.c r0 = Dj.c.f2977a
            java.lang.Object r0 = m(r2, r1, r0)
            return r0
        L3c4:
            boolean r3 = r5 instanceof Ei.f0
            if (r3 == 0) goto L3d7
            boolean r3 = r1.f25080j
            if (r3 == 0) goto L3d7
            Ei.f0 r5 = (Ei.f0) r5
            uj.H r0 = r5.H()
            java.lang.Object r0 = m(r0, r1, r2)
            return r0
        L3d7:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unknown type "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L3eb:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "no descriptor for type constructor of "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L3ff:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r6)
            r0.append(r10)
            r0.append(r5)
            java.lang.Class r1 = r10.getClass()
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.String r0 = J3.C1330c.c(r2, r1, r0)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L41e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r6)
            r0.append(r10)
            r0.append(r5)
            java.lang.Class r1 = r10.getClass()
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.String r0 = J3.C1330c.c(r2, r1, r0)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L43d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r6)
            r0.append(r10)
            r0.append(r5)
            java.lang.Class r1 = r10.getClass()
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.String r0 = J3.C1330c.c(r2, r1, r0)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    public static int n(int r4) {
            long r0 = (long) r4
            r2 = -862048943(0xffffffffcc9e2d51, double:NaN)
            long r0 = r0 * r2
            int r4 = (int) r0
            r0 = 15
            int r4 = java.lang.Integer.rotateLeft(r4, r0)
            long r0 = (long) r4
            r2 = 461845907(0x1b873593, double:2.281821963E-315)
            long r0 = r0 * r2
            int r4 = (int) r0
            return r4
    }

    public static int o(java.lang.Object r0) {
            if (r0 != 0) goto L4
            r0 = 0
            goto L8
        L4:
            int r0 = r0.hashCode()
        L8:
            int r0 = n(r0)
            return r0
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f1241a
            switch(r2) {
                case 3: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.Z()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
        L16:
            com.google.android.gms.internal.measurement.t5 r2 = com.google.android.gms.internal.measurement.C4697t5.f53887b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.w5 r2 = (com.google.android.gms.internal.measurement.InterfaceC4718w5) r2
            boolean r2 = r2.e()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}

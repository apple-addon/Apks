package Ki;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f11254b;

    public /* synthetic */ n() {
            r1 = this;
            r0 = 2
            r1.f11253a = r0
            r1.<init>()
            return
    }

    public /* synthetic */ n(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f11253a = r2
            r0.f11254b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r13) {
            r12 = this;
            int r0 = r12.f11253a
            switch(r0) {
                case 0: goto L137;
                case 1: goto L120;
                case 2: goto L10f;
                case 3: goto L27;
                default: goto L5;
            }
        L5:
            m1.A r13 = (p252m1.A) r13
            java.lang.String r0 = "coordinates"
            kotlin.jvm.internal.l.g(r13, r0)
            r0 = 0
            long r0 = r13.I(r0)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r13 = (int) r0
            float r13 = java.lang.Float.intBitsToFloat(r13)
            java.lang.Object r12 = r12.f11254b
            z0.q0 r12 = (p506z0.InterfaceC6995q0) r12
            r12.o(r13)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L27:
            qj.j$a r13 = (p348qj.C6247j.a) r13
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.Object r12 = r12.f11254b
            qj.j r12 = (p348qj.C6247j) r12
            r12.getClass()
            qj.l r0 = r12.f74436a
            java.lang.Iterable<Gi.b> r1 = r0.f74451k
            java.util.Iterator r1 = r1.iterator()
        L3d:
            boolean r2 = r1.hasNext()
            dj.b r3 = r13.f74438a
            if (r2 == 0) goto L53
            java.lang.Object r2 = r1.next()
            Gi.b r2 = (Gi.b) r2
            Ei.e r2 = r2.c(r3)
            if (r2 == 0) goto L3d
            goto L10e
        L53:
            java.util.Set<dj.b> r1 = p348qj.C6247j.f74435c
            boolean r1 = r1.contains(r3)
            r2 = 0
            if (r1 == 0) goto L5e
            goto L10e
        L5e:
            qj.h r13 = r13.f74439b
            if (r13 != 0) goto L6c
            qj.i r13 = r0.f74444d
            qj.h r13 = r13.a(r3)
            if (r13 != 0) goto L6c
            goto L10e
        L6c:
            dj.b r1 = r3.e()
            aj.c r6 = r13.f74431a
            Yi.b r11 = r13.f74432b
            aj.a r8 = r13.f74433c
            if (r1 == 0) goto La0
            Ei.e r12 = r12.a(r1, r2)
            boolean r0 = r12 instanceof p388sj.j
            if (r0 == 0) goto L83
            sj.j r12 = (p388sj.j) r12
            goto L84
        L83:
            r12 = r2
        L84:
            if (r12 != 0) goto L88
            goto L10e
        L88:
            dj.f r0 = r3.f()
            sj.j$a r1 = r12.U()
            java.util.Set r1 = r1.m()
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L9c
            goto L10e
        L9c:
            qj.n r12 = r12.f75739x
        L9e:
            r5 = r12
            goto L104
        La0:
            dj.c r1 = r3.f56893a
            Ei.O r0 = r0.f74446f
            java.util.ArrayList r0 = Ei.N.g(r0, r1)
            java.util.Iterator r0 = r0.iterator()
        Lac:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Ld9
            java.lang.Object r1 = r0.next()
            r4 = r1
            Ei.I r4 = (Ei.I) r4
            boolean r5 = r4 instanceof p348qj.AbstractC6252o
            if (r5 == 0) goto Lda
            qj.o r4 = (p348qj.AbstractC6252o) r4
            dj.f r5 = r3.f()
            r4.getClass()
            qj.p r4 = (p348qj.p) r4
            nj.l r4 = r4.l()
            sj.q r4 = (p388sj.q) r4
            java.util.Set r4 = r4.m()
            boolean r4 = r4.contains(r5)
            if (r4 == 0) goto Lac
            goto Lda
        Ld9:
            r1 = r2
        Lda:
            r5 = r1
            Ei.I r5 = (Ei.I) r5
            if (r5 != 0) goto Le0
            goto L10e
        Le0:
            aj.g r7 = new aj.g
            Yi.s r0 = r11.f27061g0
            java.lang.String r1 = "getTypeTable(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r7.<init>(r0)
            aj.h r0 = p021aj.h.f29181b
            Yi.v r0 = r11.f27064i0
            java.lang.String r1 = "getVersionRequirementTable(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            aj.h r0 = aj.h.a.a(r0)
            r10 = 0
            qj.l r4 = r12.f74436a
            r9 = r8
            r8 = r0
            qj.n r12 = r4.a(r5, r6, r7, r8, r9, r10)
            r8 = r9
            goto L9e
        L104:
            sj.j r4 = new sj.j
            Ei.b0 r9 = r13.f74434d
            r7 = r6
            r6 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            r2 = r4
        L10e:
            return r2
        L10f:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            java.lang.Object r12 = r12.f11254b
            i1.F r12 = (p173i1.F) r12
            if (r12 == 0) goto L11d
            r12.f59426c = r13
        L11d:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L120:
            Vi.Z$a$a r13 = (Vi.Z.a.C0253a) r13
            java.lang.String r0 = "$this$function"
            kotlin.jvm.internal.l.g(r13, r0)
            Vi.h r0 = Vi.Q.f24269b
            Vi.h[] r0 = new Vi.C2611h[]{r0}
            java.lang.Object r12 = r12.f11254b
            java.lang.String r12 = (java.lang.String) r12
            r13.b(r12, r0)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L137:
            java.lang.reflect.Method r13 = (java.lang.reflect.Method) r13
            boolean r0 = r13.isSynthetic()
            r1 = 0
            if (r0 == 0) goto L141
            goto L183
        L141:
            java.lang.Object r12 = r12.f11254b
            Ki.t r12 = (Ki.t) r12
            java.lang.Class<?> r12 = r12.f11260a
            boolean r12 = r12.isEnum()
            r0 = 1
            if (r12 == 0) goto L182
            java.lang.String r12 = r13.getName()
            java.lang.String r2 = "values"
            boolean r2 = kotlin.jvm.internal.l.c(r12, r2)
            if (r2 == 0) goto L16a
            java.lang.Class[] r12 = r13.getParameterTypes()
            java.lang.String r13 = "getParameterTypes(...)"
            kotlin.jvm.internal.l.f(r12, r13)
            int r12 = r12.length
            if (r12 != 0) goto L168
            r12 = r0
            goto L180
        L168:
            r12 = r1
            goto L180
        L16a:
            java.lang.String r2 = "valueOf"
            boolean r12 = kotlin.jvm.internal.l.c(r12, r2)
            if (r12 == 0) goto L168
            java.lang.Class[] r12 = r13.getParameterTypes()
            java.lang.Class<java.lang.String> r13 = java.lang.String.class
            java.lang.Class[] r13 = new java.lang.Class[]{r13}
            boolean r12 = java.util.Arrays.equals(r12, r13)
        L180:
            if (r12 != 0) goto L183
        L182:
            r1 = r0
        L183:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r1)
            return r12
    }
}

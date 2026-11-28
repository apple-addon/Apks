package Wi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e<A, C> extends Wi.f<A, Wi.i<? extends A, ? extends C>> implements p348qj.InterfaceC6241d<A, C> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p408tj.g<Wi.u, Wi.i<A, C>> f25092b;

    public e(p408tj.c r1, Ji.g r2) {
            r0 = this;
            r0.<init>(r2)
            Wi.a r2 = new Wi.a
            r2.<init>(r0)
            tj.c$k r1 = r1.e(r2)
            r0.f25092b = r1
            return
    }

    @Override // p348qj.InterfaceC6241d
    public final C e(p348qj.H r8, Yi.m r9, p426uj.AbstractC6333z r10) {
            r7 = this;
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r9, r0)
            qj.c r4 = p348qj.EnumC6240c.PROPERTY_GETTER
            Wi.b r6 = Wi.C2671b.f25083a
            r1 = r7
            r2 = r8
            r3 = r9
            r5 = r10
            java.lang.Object r7 = r1.s(r2, r3, r4, r5, r6)
            return r7
    }

    @Override // p348qj.InterfaceC6241d
    public final C g(p348qj.H r8, Yi.m r9, p426uj.AbstractC6333z r10) {
            r7 = this;
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r9, r0)
            qj.c r4 = p348qj.EnumC6240c.PROPERTY
            Wi.c r6 = Wi.C2672c.f25084a
            r1 = r7
            r2 = r8
            r3 = r9
            r5 = r10
            java.lang.Object r7 = r1.s(r2, r3, r4, r5, r6)
            return r7
    }

    public final C s(p348qj.H r10, Yi.m r11, p348qj.EnumC6240c r12, p426uj.AbstractC6333z r13, p308oi.p<? super Wi.i<? extends A, ? extends C>, ? super Wi.x, ? extends C> r14) {
            r9 = this;
            aj.b$a r0 = p021aj.b.f29137B
            int r1 = r11.f27235d
            java.lang.Boolean r5 = r0.c(r1)
            boolean r6 = p065cj.h.d(r11)
            r0 = r9
            Wi.j r0 = (Wi.j) r0
            cj.e r8 = r0.f25103f
            Ji.g r7 = r9.f25093a
            r3 = 1
            r4 = 1
            r2 = r10
            Wi.u r10 = Wi.f.b.a(r2, r3, r4, r5, r6, r7, r8)
            r0 = 0
            if (r10 != 0) goto L34
            boolean r10 = r2 instanceof qj.H.a
            if (r10 == 0) goto L33
            r10 = r2
            qj.H$a r10 = (qj.H.a) r10
            Ei.b0 r10 = r10.f74394c
            boolean r1 = r10 instanceof Wi.w
            if (r1 == 0) goto L2d
            Wi.w r10 = (Wi.w) r10
            goto L2e
        L2d:
            r10 = r0
        L2e:
            if (r10 == 0) goto L33
            Wi.u r10 = r10.f25151b
            goto L34
        L33:
            r10 = r0
        L34:
            if (r10 != 0) goto L37
            goto L67
        L37:
            Xi.a r1 = r10.b()
            cj.e r1 = r1.f26434b
            cj.e r3 = Wi.m.f25128e
            java.lang.String r4 = "version"
            kotlin.jvm.internal.l.g(r3, r4)
            int r4 = r3.f29132b
            int r5 = r3.f29133c
            int r3 = r3.f29134d
            boolean r1 = r1.a(r4, r5, r3)
            aj.g r3 = r2.f74393b
            aj.c r2 = r2.f74392a
            Wi.x r11 = Wi.f.n(r11, r2, r3, r12, r1)
            if (r11 != 0) goto L59
            goto L67
        L59:
            tj.g<Wi.u, Wi.i<A, C>> r9 = r9.f25092b
            tj.c$k r9 = (tj.c.k) r9
            java.lang.Object r9 = r9.invoke(r10)
            java.lang.Object r9 = r14.invoke(r9, r11)
            if (r9 != 0) goto L68
        L67:
            return r0
        L68:
            boolean r10 = Bi.w.a(r13)
            if (r10 == 0) goto Lc0
            ij.g r9 = (p190ij.g) r9
            boolean r10 = r9 instanceof p190ij.d
            if (r10 == 0) goto L84
            ij.z r10 = new ij.z
            ij.d r9 = (p190ij.d) r9
            T r9 = r9.f59905a
            java.lang.Number r9 = (java.lang.Number) r9
            byte r9 = r9.byteValue()
            r10.<init>(r9)
            return r10
        L84:
            boolean r10 = r9 instanceof p190ij.w
            if (r10 == 0) goto L98
            ij.C r10 = new ij.C
            ij.w r9 = (p190ij.w) r9
            T r9 = r9.f59905a
            java.lang.Number r9 = (java.lang.Number) r9
            short r9 = r9.shortValue()
            r10.<init>(r9)
            return r10
        L98:
            boolean r10 = r9 instanceof p190ij.m
            if (r10 == 0) goto Lac
            ij.A r10 = new ij.A
            ij.m r9 = (p190ij.m) r9
            T r9 = r9.f59905a
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r10.<init>(r9)
            return r10
        Lac:
            boolean r10 = r9 instanceof p190ij.u
            if (r10 == 0) goto Lc0
            ij.B r10 = new ij.B
            ij.u r9 = (p190ij.u) r9
            T r9 = r9.f59905a
            java.lang.Number r9 = (java.lang.Number) r9
            long r11 = r9.longValue()
            r10.<init>(r11)
            return r10
        Lc0:
            return r9
    }
}

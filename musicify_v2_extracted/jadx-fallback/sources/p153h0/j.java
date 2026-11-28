package p153h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.l<p308oi.l<? super p090e0.b, ? extends java.lang.Boolean>, kotlin.Unit> {
        @Override // p308oi.l
        public final kotlin.Unit invoke(p308oi.l<? super p090e0.b, ? extends java.lang.Boolean> r1) {
                r0 = this;
                oi.l r1 = (p308oi.l) r1
                java.lang.Object r0 = r0.receiver
                d0.a r0 = (p068d0.a) r0
                F.H<oi.l<e0.b, java.lang.Boolean>> r0 = r0.f56509b
                r0.g(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public static final p090e0.c a(p291o1.InterfaceC5569j r13) {
            d0.a r2 = new d0.a
            r2.<init>()
            h0.j$a r0 = new h0.j$a
            java.lang.String r5 = "addFilter$foundation(Lkotlin/jvm/functions/Function1;)V"
            r6 = 0
            r1 = 1
            java.lang.Class<d0.a> r3 = p068d0.a.class
            java.lang.String r4 = "addFilter"
            r0.<init>(r1, r2, r3, r4, r5, r6)
            K.F r1 = new K.F
            r3 = 5
            r1.<init>(r2, r3)
            h0.e r3 = p153h0.e.f58978a
            Q7.j r4 = new Q7.j
            r5 = 3
            r4.<init>(r1, r5, r0)
            R6.b.i(r13, r3, r4)
            F.H r13 = new F.H
            r0 = 0
            r13.<init>(r0)
            F.H<e0.b> r1 = r2.f56508a
            java.lang.Object[] r3 = r1.f3526a
            int r1 = r1.f3527b
            r4 = 1
            r5 = 0
            r8 = r0
            r7 = r4
            r6 = r5
        L34:
            e0.f r9 = p090e0.f.f57075b
            if (r6 >= r1) goto L6e
            r10 = r3[r6]
            e0.b r10 = (p090e0.b) r10
            if (r7 == 0) goto L40
            if (r10 == r9) goto L6b
        L40:
            if (r10 != r9) goto L45
            if (r8 != r9) goto L45
            goto L61
        L45:
            if (r10 != r9) goto L48
            goto L66
        L48:
            F.H<oi.l<e0.b, java.lang.Boolean>> r7 = r2.f56509b
            java.lang.Object[] r9 = r7.f3526a
            int r7 = r7.f3527b
            r11 = r5
        L4f:
            if (r11 >= r7) goto L66
            r12 = r9[r11]
            oi.l r12 = (p308oi.l) r12
            java.lang.Object r12 = r12.invoke(r10)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != 0) goto L63
        L61:
            r7 = r5
            goto L6b
        L63:
            int r11 = r11 + 1
            goto L4f
        L66:
            r13.g(r10)
            r7 = r5
            r8 = r10
        L6b:
            int r6 = r6 + 1
            goto L34
        L6e:
            boolean r1 = r13.d()
            if (r1 == 0) goto L75
            goto L7c
        L75:
            java.lang.Object[] r0 = r13.f3526a
            int r1 = r13.f3527b
            int r1 = r1 - r4
            r0 = r0[r1]
        L7c:
            e0.b r0 = (p090e0.b) r0
            if (r0 != r9) goto L86
            int r0 = r13.f3527b
            int r0 = r0 - r4
            r13.l(r0)
        L86:
            e0.c r0 = new e0.c
            F.H$b<E> r1 = r13.f3483c
            if (r1 == 0) goto L8d
            goto L94
        L8d:
            F.H$b r1 = new F.H$b
            r1.<init>(r13)
            r13.f3483c = r1
        L94:
            r0.<init>(r1)
            return r0
    }
}

package p426uj;

/* JADX INFO: renamed from: uj.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6310b extends p426uj.AbstractC6314f {
    public AbstractC6310b(p408tj.c r1) {
            r0 = this;
            if (r1 == 0) goto L6
            r0.<init>(r1)
            return
        L6:
            r0 = 0
            o(r0)
            r0 = 0
            throw r0
    }

    public static /* synthetic */ void o(int r9) {
            r0 = 4
            r1 = 3
            r2 = 1
            if (r9 == r2) goto Lc
            if (r9 == r1) goto Lc
            if (r9 == r0) goto Lc
            java.lang.String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Le
        Lc:
            java.lang.String r3 = "@NotNull method %s.%s must not return null"
        Le:
            r4 = 2
            if (r9 == r2) goto L17
            if (r9 == r1) goto L17
            if (r9 == r0) goto L17
            r5 = r1
            goto L18
        L17:
            r5 = r4
        L18:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor"
            r7 = 0
            if (r9 == r2) goto L2f
            if (r9 == r4) goto L2a
            if (r9 == r1) goto L2f
            if (r9 == r0) goto L2f
            java.lang.String r8 = "storageManager"
            r5[r7] = r8
            goto L31
        L2a:
            java.lang.String r8 = "classifier"
            r5[r7] = r8
            goto L31
        L2f:
            r5[r7] = r6
        L31:
            if (r9 == r2) goto L3f
            if (r9 == r1) goto L3a
            if (r9 == r0) goto L3a
            r5[r2] = r6
            goto L43
        L3a:
            java.lang.String r6 = "getAdditionalNeighboursInSupertypeGraph"
            r5[r2] = r6
            goto L43
        L3f:
            java.lang.String r6 = "getBuiltIns"
            r5[r2] = r6
        L43:
            if (r9 == r2) goto L54
            if (r9 == r4) goto L50
            if (r9 == r1) goto L54
            if (r9 == r0) goto L54
            java.lang.String r6 = "<init>"
            r5[r4] = r6
            goto L54
        L50:
            java.lang.String r6 = "isSameClassifier"
            r5[r4] = r6
        L54:
            java.lang.String r3 = java.lang.String.format(r3, r5)
            if (r9 == r2) goto L64
            if (r9 == r1) goto L64
            if (r9 == r0) goto L64
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r3)
            goto L69
        L64:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r3)
        L69:
            throw r9
    }

    @Override // p426uj.Y
    public /* bridge */ /* synthetic */ Ei.InterfaceC1075h d() {
            r0 = this;
            Ei.e r0 = r0.p()
            return r0
    }

    @Override // p426uj.AbstractC6319k
    public final boolean f(Ei.InterfaceC1075h r5) {
            r4 = this;
            boolean r0 = r5 instanceof Ei.InterfaceC1072e
            r1 = 0
            if (r0 == 0) goto L73
            Ei.e r4 = r4.p()
            java.lang.String r0 = "first"
            kotlin.jvm.internal.l.g(r4, r0)
            dj.f r0 = r4.getName()
            dj.f r2 = r5.getName()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            r2 = 1
            if (r0 != 0) goto L1f
        L1d:
            r4 = r1
            goto L70
        L1f:
            Ei.k r4 = r4.d()
            Ei.k r5 = r5.d()
        L27:
            if (r4 == 0) goto L51
            if (r5 == 0) goto L51
            boolean r0 = r4 instanceof Ei.D
            if (r0 == 0) goto L32
            boolean r4 = r5 instanceof Ei.D
            goto L70
        L32:
            boolean r0 = r5 instanceof Ei.D
            if (r0 == 0) goto L37
            goto L1d
        L37:
            boolean r0 = r4 instanceof Ei.I
            if (r0 == 0) goto L53
            boolean r0 = r5 instanceof Ei.I
            if (r0 == 0) goto L1d
            Ei.I r4 = (Ei.I) r4
            dj.c r4 = r4.c()
            Ei.I r5 = (Ei.I) r5
            dj.c r5 = r5.c()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L1d
        L51:
            r4 = r2
            goto L70
        L53:
            boolean r0 = r5 instanceof Ei.I
            if (r0 == 0) goto L58
            goto L1d
        L58:
            dj.f r0 = r4.getName()
            dj.f r3 = r5.getName()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r3)
            if (r0 != 0) goto L67
            goto L1d
        L67:
            Ei.k r4 = r4.d()
            Ei.k r5 = r5.d()
            goto L27
        L70:
            if (r4 == 0) goto L73
            return r2
        L73:
            return r1
    }

    @Override // p426uj.AbstractC6314f
    public final p426uj.AbstractC6333z h() {
            r3 = this;
            Ei.e r0 = r3.p()
            r1 = 0
            if (r0 == 0) goto L24
            dj.f r2 = Bi.m.f1460e
            dj.d r2 = Bi.s.a.f1519a
            boolean r2 = Bi.m.b(r0, r2)
            if (r2 != 0) goto L23
            dj.d r2 = Bi.s.a.f1521b
            boolean r0 = Bi.m.b(r0, r2)
            if (r0 == 0) goto L1a
            goto L23
        L1a:
            Bi.m r3 = r3.j()
            uj.H r3 = r3.e()
            return r3
        L23:
            return r1
        L24:
            r3 = 107(0x6b, float:1.5E-43)
            Bi.m.a(r3)
            throw r1
    }

    @Override // p426uj.AbstractC6314f
    public final java.util.Collection<p426uj.AbstractC6333z> i(boolean r3) {
            r2 = this;
            Ei.e r2 = r2.p()
            Ei.k r2 = r2.d()
            boolean r0 = r2 instanceof Ei.InterfaceC1072e
            if (r0 != 0) goto L17
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            if (r2 == 0) goto L11
            return r2
        L11:
            r2 = 3
            o(r2)
            r2 = 0
            throw r2
        L17:
            Dj.d r0 = new Dj.d
            r0.<init>()
            Ei.e r2 = (Ei.InterfaceC1072e) r2
            uj.H r1 = r2.m()
            r0.add(r1)
            Ei.e r2 = r2.k0()
            if (r3 == 0) goto L34
            if (r2 == 0) goto L34
            uj.H r2 = r2.m()
            r0.add(r2)
        L34:
            return r0
    }

    @Override // p426uj.Y
    public final Bi.m j() {
            r0 = this;
            Ei.e r0 = r0.p()
            Bi.m r0 = p232kj.d.e(r0)
            if (r0 == 0) goto Lb
            return r0
        Lb:
            r0 = 1
            o(r0)
            r0 = 0
            throw r0
    }

    public abstract Ei.InterfaceC1072e p();
}

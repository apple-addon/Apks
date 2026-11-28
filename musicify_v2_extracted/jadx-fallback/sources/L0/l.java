package L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements L0.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final L0.u f11338e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Map<java.lang.Object, java.util.Map<java.lang.String, java.util.List<java.lang.Object>>> f11339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.K<java.lang.Object, L0.n> f11340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public L0.n f11341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final L0.g f11342d;

    static {
            L0.h r0 = new L0.h
            r1 = 0
            r0.<init>(r1)
            I.d1 r1 = new I.d1
            r2 = 1
            r1.<init>(r2)
            L0.u r2 = new L0.u
            r2.<init>(r0, r1)
            L0.l.f11338e = r2
            return
    }

    public l() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public /* synthetic */ l(int r1) {
            r0 = this;
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.<init>(r1)
            return
    }

    public l(java.util.Map<java.lang.Object, java.util.Map<java.lang.String, java.util.List<java.lang.Object>>> r2) {
            r1 = this;
            r1.<init>()
            r1.f11339a = r2
            F.K r2 = F.W.b()
            r1.f11340b = r2
            L0.g r2 = new L0.g
            r0 = 0
            r2.<init>(r1, r0)
            r1.f11342d = r2
            return
    }

    @Override // L0.f
    public final void e(java.lang.Object r8, H0.h r9, p506z0.InterfaceC6988n r10, int r11) {
            r7 = this;
            r0 = 0
            r1 = 1
            r2 = 533563200(0x1fcd8740, float:8.704463E-20)
            z0.q r10 = r10.i(r2)
            r2 = r11 & 6
            if (r2 != 0) goto L18
            boolean r2 = r10.C(r8)
            if (r2 == 0) goto L15
            r2 = 4
            goto L16
        L15:
            r2 = 2
        L16:
            r2 = r2 | r11
            goto L19
        L18:
            r2 = r11
        L19:
            r3 = r11 & 48
            if (r3 != 0) goto L29
            boolean r3 = r10.C(r9)
            if (r3 == 0) goto L26
            r3 = 32
            goto L28
        L26:
            r3 = 16
        L28:
            r2 = r2 | r3
        L29:
            r3 = r11 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L39
            boolean r3 = r10.C(r7)
            if (r3 == 0) goto L36
            r3 = 256(0x100, float:3.59E-43)
            goto L38
        L36:
            r3 = 128(0x80, float:1.8E-43)
        L38:
            r2 = r2 | r3
        L39:
            r3 = r2 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r3 == r4) goto L41
            r3 = r1
            goto L42
        L41:
            r3 = r0
        L42:
            r1 = r1 & r2
            boolean r1 = r10.s(r1, r3)
            if (r1 == 0) goto Ldb
            r10.E(r8)
            java.lang.Object r1 = r10.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r3) goto L98
            L0.g r1 = r7.f11342d
            java.lang.Object r4 = r1.invoke(r8)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L7b
            L0.r r4 = new L0.r
            java.util.Map<java.lang.Object, java.util.Map<java.lang.String, java.util.List<java.lang.Object>>> r5 = r7.f11339a
            java.lang.Object r5 = r5.get(r8)
            java.util.Map r5 = (java.util.Map) r5
            z0.E1 r6 = L0.q.f11351a
            L0.o r6 = new L0.o
            r6.<init>(r5, r1)
            r4.<init>(r6)
            r10.t(r4)
            r1 = r4
            goto L98
        L7b:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "Type of the key "
            r7.<init>(r9)
            r7.append(r8)
            java.lang.String r8 = " is not supported. On Android you can only use types which can be stored inside the Bundle."
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        L98:
            L0.r r1 = (L0.r) r1
            z0.E1 r4 = L0.q.f11351a
            z0.P0 r4 = r4.b(r1)
            z0.O0<k5.e> r5 = l5.a.f63429a
            z0.P0 r5 = r5.b(r1)
            z0.P0[] r4 = new p506z0.P0[]{r4, r5}
            r2 = r2 & 112(0x70, float:1.57E-43)
            r5 = 8
            r2 = r2 | r5
            p506z0.F.b(r4, r9, r10, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            boolean r4 = r10.C(r7)
            boolean r5 = r10.C(r8)
            r4 = r4 | r5
            boolean r5 = r10.C(r1)
            r4 = r4 | r5
            java.lang.Object r5 = r10.A()
            if (r4 != 0) goto Lca
            if (r5 != r3) goto Ld2
        Lca:
            L0.i r5 = new L0.i
            r5.<init>(r7, r8, r1, r0)
            r10.t(r5)
        Ld2:
            oi.l r5 = (p308oi.l) r5
            p506z0.V.c(r2, r5, r10)
            r10.x()
            goto Lde
        Ldb:
            r10.I()
        Lde:
            z0.S0 r10 = r10.a0()
            if (r10 == 0) goto Leb
            L0.j r0 = new L0.j
            r0.<init>(r7, r8, r9, r11)
            r10.f85921d = r0
        Leb:
            return
    }
}

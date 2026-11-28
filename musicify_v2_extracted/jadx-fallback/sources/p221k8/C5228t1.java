package p221k8;

/* JADX INFO: renamed from: k8.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5228t1 implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List f62525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l f62526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Sb.B3 f62527c;

    public C5228t1(java.util.List r1, p308oi.l r2, Sb.B3 r3) {
            r0 = this;
            r0.<init>()
            r0.f62525a = r1
            r0.f62526b = r2
            r0.f62527c = r3
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(U.InterfaceC2404d r10, java.lang.Integer r11, p506z0.InterfaceC6988n r12, java.lang.Integer r13) {
            r9 = this;
            U.d r10 = (U.InterfaceC2404d) r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            r6 = r12
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r13 = (java.lang.Number) r13
            int r12 = r13.intValue()
            r13 = r12 & 6
            if (r13 != 0) goto L20
            boolean r10 = r6.O(r10)
            if (r10 == 0) goto L1d
            r10 = 4
            goto L1e
        L1d:
            r10 = 2
        L1e:
            r10 = r10 | r12
            goto L21
        L20:
            r10 = r12
        L21:
            r12 = r12 & 48
            if (r12 != 0) goto L31
            boolean r12 = r6.e(r11)
            if (r12 == 0) goto L2e
            r12 = 32
            goto L30
        L2e:
            r12 = 16
        L30:
            r10 = r10 | r12
        L31:
            r12 = r10 & 147(0x93, float:2.06E-43)
            r13 = 146(0x92, float:2.05E-43)
            r0 = 0
            r1 = 1
            if (r12 == r13) goto L3b
            r12 = r1
            goto L3c
        L3b:
            r12 = r0
        L3c:
            r10 = r10 & r1
            boolean r10 = r6.s(r10, r12)
            if (r10 == 0) goto L95
            java.util.List r10 = r9.f62525a
            java.lang.Object r10 = r10.get(r11)
            j8.C r10 = (p200j8.C) r10
            r12 = 1485688325(0x588dce05, float:1.2473279E15)
            r6.P(r12)
            r12 = 325023056(0x135f7550, float:2.8204397E-27)
            r6.P(r12)
            oi.l r12 = r9.f62526b
            boolean r13 = r6.O(r12)
            boolean r2 = r6.O(r10)
            r13 = r13 | r2
            java.lang.Object r2 = r6.A()
            if (r13 != 0) goto L6c
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r13) goto L74
        L6c:
            k8.s1 r2 = new k8.s1
            r2.<init>(r12, r10)
            r6.t(r2)
        L74:
            oi.a r2 = (p308oi.a) r2
            r6.J()
            Sb.B3 r9 = r9.f62527c
            java.util.List<T> r9 = r9.f19361a
            int r9 = r9.size()
            int r9 = r9 - r1
            if (r11 >= r9) goto L86
            r3 = r1
            goto L87
        L86:
            r3 = r0
        L87:
            r7 = 0
            r8 = 50
            r1 = 0
            r4 = 0
            r5 = 0
            r0 = r10
            p221k8.C5220q1.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r6.J()
            goto L98
        L95:
            r6.I()
        L98:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}

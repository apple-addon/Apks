package Wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f24843n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Wb.C2668b f24844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.A0 f24845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.A0 f24846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C7012z0 f24847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.C7012z0 f24848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p506z0.M f24849f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p506z0.M f24850g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p506z0.M f24851h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p506z0.M f24852i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p506z0.M f24853j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p506z0.C0 f24854k;
    public final I.C1231c<java.lang.Float, I.C1255o> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Nj.J0 f24855m;

    public A(int r2, int r3, Wb.C2668b r4) {
            r1 = this;
            java.lang.String r0 = "config"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f24844a = r4
            z0.A0 r4 = new z0.A0
            r4.<init>(r2)
            r1.f24845b = r4
            z0.A0 r2 = new z0.A0
            r2.<init>(r3)
            r1.f24846c = r2
            z0.z0 r2 = new z0.z0
            r3 = 0
            r2.<init>(r3)
            r1.f24847d = r2
            z0.z0 r2 = new z0.z0
            r2.<init>(r3)
            r1.f24848e = r2
            Ck.F r2 = new Ck.F
            r4 = 2
            r2.<init>(r1, r4)
            z0.M r2 = C4.f.f(r2)
            r1.f24849f = r2
            Ck.G r2 = new Ck.G
            r2.<init>(r1, r4)
            z0.M r2 = C4.f.f(r2)
            r1.f24850g = r2
            E5.a r2 = new E5.a
            r4 = 3
            r2.<init>(r1, r4)
            z0.M r2 = C4.f.f(r2)
            r1.f24851h = r2
            Sa.o r2 = new Sa.o
            r4 = 2
            r2.<init>(r1, r4)
            z0.M r2 = C4.f.f(r2)
            r1.f24852i = r2
            Sa.p r2 = new Sa.p
            r4 = 1
            r2.<init>(r1, r4)
            z0.M r2 = C4.f.f(r2)
            r1.f24853j = r2
            r2 = 0
            z0.C0 r2 = C4.f.h(r2)
            r1.f24854k = r2
            I.c r2 = I.C1235e.a(r3)
            r1.l = r2
            return
    }

    public final int a(Wb.C r2) {
            r1 = this;
            Wb.C r0 = Wb.C.Start
            if (r2 != r0) goto Lb
            z0.A0 r1 = r1.f24845b
            int r1 = r1.p()
            return r1
        Lb:
            z0.A0 r1 = r1.f24846c
            int r1 = r1.p()
            return r1
    }

    public final void b(float r9) {
            r8 = this;
            Nj.J0 r0 = r8.f24855m
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)
        L8:
            r8.f24855m = r1
            z0.C0 r0 = r8.f24854k
            r0.setValue(r1)
            z0.z0 r0 = r8.f24847d
            float r1 = r0.a()
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 > 0) goto L1b
            return
        L1b:
            Wb.C r1 = Wb.C.End
            java.lang.String r3 = "side"
            kotlin.jvm.internal.l.g(r1, r3)
            int r1 = r8.a(r1)
            if (r1 <= 0) goto L2e
            float r1 = r0.a()
            float r1 = -r1
            goto L2f
        L2e:
            r1 = r2
        L2f:
            Wb.C r4 = Wb.C.Start
            kotlin.jvm.internal.l.g(r4, r3)
            int r3 = r8.a(r4)
            if (r3 <= 0) goto L3f
            float r0 = r0.a()
            goto L40
        L3f:
            r0 = r2
        L40:
            Wb.C$a r3 = Wb.C.Companion
            z0.z0 r4 = r8.f24848e
            float r5 = r4.a()
            r3.getClass()
            Wb.C r3 = Wb.C.a.a(r5)
            if (r3 == 0) goto L5c
            int r3 = r8.a(r3)
            float r3 = (float) r3
            float r5 = r8.e()
            float r5 = r5 * r3
            goto L5d
        L5c:
            r5 = r2
        L5d:
            float r3 = r8.d()
            float r6 = r8.e()
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            r6 = 1
            r7 = 0
            if (r3 < 0) goto L75
            float r3 = r8.d()
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L75
            r3 = r6
            goto L76
        L75:
            r3 = r7
        L76:
            int r5 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r5 <= 0) goto L82
            float r5 = r4.a()
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 >= 0) goto L90
        L82:
            int r5 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r5 >= 0) goto L8f
            float r5 = r4.a()
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 > 0) goto L8f
            goto L90
        L8f:
            r6 = r7
        L90:
            if (r3 == 0) goto L99
            if (r6 == 0) goto L99
            Wb.b r8 = r8.f24844a
            float r8 = r8.f24870i
            float r9 = r9 * r8
        L99:
            float r8 = r4.a()
            float r8 = r8 + r9
            float r8 = p425ui.j.g(r8, r1, r0)
            r4.o(r8)
            return
    }

    public final float c(Wb.C r5) {
            r4 = this;
            int r0 = r4.a(r5)
            float r0 = (float) r0
            float r1 = r4.e()
            float r1 = r1 * r0
            int r5 = r4.a(r5)
            float r5 = (float) r5
            float r0 = r4.e()
            float r0 = r0 * r5
            z0.z0 r5 = r4.f24847d
            float r5 = r5.a()
            float r5 = r5 - r0
            Wb.b r2 = r4.f24844a
            float r2 = r2.f24864c
            float r5 = r5 * r2
            float r5 = r5 + r0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            r2 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r0 > 0) goto L32
            float r4 = r4.d()
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 <= 0) goto L31
            return r3
        L31:
            return r2
        L32:
            float r4 = r4.d()
            float r4 = r4 - r1
            float r5 = r5 - r1
            float r4 = r4 / r5
            float r4 = p425ui.j.g(r4, r2, r3)
            return r4
    }

    public final float d() {
            r0 = this;
            z0.M r0 = r0.f24849f
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }

    public final float e() {
            r2 = this;
            z0.z0 r0 = r2.f24847d
            float r0 = r0.a()
            Wb.b r2 = r2.f24844a
            float r2 = r2.f24863b
            float r0 = r0 * r2
            r2 = 0
            int r1 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r1 >= 0) goto L11
            return r2
        L11:
            return r0
    }

    public final int f(Wb.C r2, int r3) {
            r1 = this;
            Wb.C r0 = Wb.C.Start
            if (r2 != r0) goto L5
            return r3
        L5:
            int r1 = r1.a(r2)
            int r1 = r1 + (-1)
            int r1 = r1 - r3
            return r1
    }

    public final java.lang.Object g(float r18, p150gi.c r19) {
            r17 = this;
            r0 = r17
            r1 = r19
            boolean r2 = r1 instanceof Wb.z
            if (r2 == 0) goto L17
            r2 = r1
            Wb.z r2 = (Wb.z) r2
            int r3 = r2.f24987e
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f24987e = r3
            goto L1c
        L17:
            Wb.z r2 = new Wb.z
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.f24985c
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f24987e
            r5 = 1
            if (r4 == 0) goto L3a
            if (r4 != r5) goto L32
            float r0 = r2.f24984b
            Wb.A r2 = r2.f24983a
            p020ai.r.b(r1)
            r9 = r0
            r0 = r2
            goto L110
        L32:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3a:
            p020ai.r.b(r1)
            z0.z0 r1 = r0.f24848e
            float r4 = r1.a()
            Wb.C$a r6 = Wb.C.Companion
            r6.getClass()
            Wb.C r6 = Wb.C.a.a(r4)
            Wb.b r7 = r0.f24844a
            z0.z0 r8 = r0.f24847d
            r9 = 0
            if (r6 != 0) goto L55
            goto Led
        L55:
            float r10 = java.lang.Math.signum(r4)
            float r4 = java.lang.Math.abs(r4)
            float r11 = java.lang.Math.abs(r18)
            Wb.x r12 = r7.f24862a
            Wb.x r13 = Wb.x.RevealOnly
            r14 = 0
            if (r12 == r13) goto Lba
            int r12 = r0.a(r6)
            float r12 = (float) r12
            float r13 = r0.e()
            float r13 = r13 * r12
            float r12 = r8.a()
            float r12 = r12 - r13
            float r15 = r7.f24864c
            float r12 = r12 * r15
            float r12 = r12 + r13
            int r12 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r12 < 0) goto L81
            r12 = r5
            goto L82
        L81:
            r12 = r14
        L82:
            float r13 = r7.f24865d
            int r15 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r15 <= 0) goto Lae
            int r15 = r0.a(r6)
            float r15 = (float) r15
            float r16 = r0.e()
            float r16 = r16 * r15
            float r15 = r7.f24866e
            float r16 = r16 * r15
            int r15 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r15 <= 0) goto Lae
            float r15 = r8.a()
            float r15 = r15 * r13
            int r13 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r13 <= 0) goto Lae
            float r13 = java.lang.Math.signum(r18)
            int r13 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r13 != 0) goto Lae
            r13 = r5
            goto Laf
        Lae:
            r13 = r14
        Laf:
            if (r12 != 0) goto Lb3
            if (r13 == 0) goto Lba
        Lb3:
            float r4 = r8.a()
        Lb7:
            float r4 = r4 * r10
            r9 = r4
            goto Led
        Lba:
            Wb.x r12 = Wb.x.FullSwipeOnly
            Wb.x r13 = r7.f24862a
            if (r13 != r12) goto Lc1
            goto Led
        Lc1:
            float r12 = r0.e()
            int r13 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
            if (r13 > 0) goto Lca
            goto Led
        Lca:
            int r6 = r0.a(r6)
            float r9 = r7.f24869h
            float r9 = r9 * r12
            int r9 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r9 <= 0) goto Ldc
            float r9 = java.lang.Math.signum(r18)
            float r9 = r9 * r10
            int r9 = (int) r9
            goto Ldd
        Ldc:
            r9 = r14
        Ldd:
            float r4 = r4 / r12
            r11 = 1065353216(0x3f800000, float:1.0)
            float r13 = r7.f24867f
            float r11 = r11 - r13
            float r11 = r11 + r4
            int r4 = (int) r11
            int r4 = r4 + r9
            int r4 = p425ui.j.h(r4, r14, r6)
            float r4 = (float) r4
            float r4 = r4 * r12
            goto Lb7
        Led:
            r1.a()
            r0.e()
            r8.a()
            r2.f24983a = r0
            r2.f24984b = r9
            r2.f24987e = r5
            float r1 = r7.f24871j
            Wb.y r4 = new Wb.y
            r5 = 0
            r4.<init>(r0, r9, r1, r5)
            java.lang.Object r1 = Nj.H.e(r4, r2)
            if (r1 != r3) goto L10b
            goto L10d
        L10b:
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L10d:
            if (r1 != r3) goto L110
            return r3
        L110:
            Wb.b r1 = r0.f24844a
            Wb.x r1 = r1.f24862a
            Wb.x r2 = Wb.x.RevealOnly
            if (r1 == r2) goto L134
            float r1 = java.lang.Math.abs(r9)
            z0.z0 r2 = r0.f24847d
            float r2 = r2.a()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L134
            Wb.C$a r1 = Wb.C.Companion
            r1.getClass()
            Wb.C r1 = Wb.C.a.a(r9)
            z0.C0 r0 = r0.f24854k
            r0.setValue(r1)
        L134:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public final java.lang.Object h(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r4 = this;
            Wb.b r0 = r4.f24844a
            float r0 = r0.f24872k
            Wb.y r1 = new Wb.y
            r2 = 0
            r3 = 0
            r1.<init>(r4, r3, r0, r2)
            java.lang.Object r4 = Nj.H.e(r1, r5)
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            if (r4 != r5) goto L14
            goto L16
        L14:
            kotlin.Unit r4 = kotlin.Unit.f62964a
        L16:
            if (r4 != r5) goto L19
            return r4
        L19:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}

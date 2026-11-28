package p299o9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f67098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f67099c;

    public /* synthetic */ b(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f67097a = r2
            r0.f67098b = r1
            r0.f67099c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r13) {
            r12 = this;
            int r0 = r12.f67097a
            switch(r0) {
                case 0: goto L75;
                default: goto L5;
            }
        L5:
            r1 = r13
            X0.e r1 = (X0.e) r1
            float r13 = p446w0.C6543z3.f80033c
            float r5 = r1.A1(r13)
            java.lang.Object r13 = r12.f67098b
            z0.D1 r13 = (p506z0.D1) r13
            java.lang.Object r0 = r13.getValue()
            V0.y r0 = (V0.C2558y) r0
            long r8 = r0.f23313a
            float r0 = p486y0.H.f84268a
            r2 = 2
            float r2 = (float) r2
            float r0 = r0 / r2
            float r0 = r1.A1(r0)
            float r11 = r5 / r2
            float r0 = r0 - r11
            X0.j r2 = new X0.j
            r3 = 0
            r4 = 0
            r6 = 0
            r7 = 30
            r2.<init>(r3, r4, r5, r6, r7)
            r3 = r8
            r8 = 0
            r9 = 0
            r5 = 0
            r10 = 108(0x6c, float:1.51E-43)
            r7 = r2
            r2 = r3
            r4 = r0
            X0.e.k1(r1, r2, r4, r5, r7, r8, r9, r10)
            java.lang.Object r12 = r12.f67099c
            z0.D1 r12 = (p506z0.D1) r12
            java.lang.Object r0 = r12.getValue()
            O1.f r0 = (O1.f) r0
            float r0 = r0.f14397a
            r2 = 0
            float r2 = (float) r2
            int r0 = O1.f.a(r0, r2)
            if (r0 <= 0) goto L72
            java.lang.Object r13 = r13.getValue()
            V0.y r13 = (V0.C2558y) r13
            long r2 = r13.f23313a
            java.lang.Object r12 = r12.getValue()
            O1.f r12 = (O1.f) r12
            float r12 = r12.f14397a
            float r12 = r1.A1(r12)
            float r4 = r12 - r11
            X0.i r7 = X0.i.f25382a
            r8 = 0
            r9 = 0
            r5 = 0
            r10 = 108(0x6c, float:1.51E-43)
            X0.e.k1(r1, r2, r4, r5, r7, r8, r9, r10)
        L72:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L75:
            o5.a r13 = (p295o5.a) r13
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.Object r0 = r12.f67098b
            o9.c r0 = (p299o9.c) r0
            o9.c$a r0 = r0.f67101b
            java.lang.Object r12 = r12.f67099c
            o9.f[] r12 = (p299o9.f[]) r12
            r0.insert(r13, r12)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}

package p024b0;

/* JADX INFO: renamed from: b0.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2986a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f34460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34462d;

    public /* synthetic */ C2986a(float r2, V0.O r3, V0.r r4) {
            r1 = this;
            r0 = 0
            r1.f34459a = r0
            r1.<init>()
            r1.f34460b = r2
            r1.f34461c = r3
            r1.f34462d = r4
            return
    }

    public /* synthetic */ C2986a(p252m1.y0 r2, p446w0.U5 r3, float r4) {
            r1 = this;
            r0 = 1
            r1.f34459a = r0
            r1.<init>()
            r1.f34461c = r2
            r1.f34462d = r3
            r1.f34460b = r4
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r13) {
            r12 = this;
            int r0 = r12.f34459a
            switch(r0) {
                case 0: goto L29;
                default: goto L5;
            }
        L5:
            m1.y0$a r13 = (m1.y0.a) r13
            java.lang.Object r0 = r12.f34462d
            w0.U5 r0 = (p446w0.U5) r0
            I.c<java.lang.Float, I.o> r0 = r0.f78649U
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r0.d()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
        L19:
            int r0 = (int) r0
            goto L1e
        L1b:
            float r0 = r12.f34460b
            goto L19
        L1e:
            java.lang.Object r12 = r12.f34461c
            m1.y0 r12 = (p252m1.y0) r12
            r1 = 0
            m1.y0.a.k(r13, r12, r0, r1)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L29:
            float r0 = r12.f34460b
            java.lang.Object r1 = r12.f34461c
            r3 = r1
            V0.O r3 = (V0.O) r3
            java.lang.Object r12 = r12.f34462d
            r7 = r12
            V0.r r7 = (V0.r) r7
            r2 = r13
            X0.c r2 = (X0.c) r2
            r2.Z1()
            X0.a$b r12 = r2.E1()
            long r10 = r12.d()
            V0.x r13 = r12.a()
            r13.save()
            X0.b r13 = r12.f25374a     // Catch: java.lang.Throwable -> L67
            r1 = 0
            r4 = 2
            X0.g.e(r13, r0, r1, r4)     // Catch: java.lang.Throwable -> L67
            r0 = 1110704128(0x42340000, float:45.0)
            r4 = 0
            r13.d(r4, r0)     // Catch: java.lang.Throwable -> L67
            r8 = 0
            r9 = 46
            r4 = 0
            r6 = 0
            X0.e.U0(r2, r3, r4, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L67
            H.C1151a.i(r12, r10)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L67:
            r0 = move-exception
            r13 = r0
            H.C1151a.i(r12, r10)
            throw r13
    }
}

package V;

/* JADX INFO: renamed from: V.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2516g implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f23135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f23136c;

    public /* synthetic */ C2516g(int r1, O0.i r2, java.lang.String r3) {
            r0 = this;
            r1 = 1
            r0.f23134a = r1
            r0.<init>()
            r0.f23135b = r2
            r0.f23136c = r3
            return
    }

    public /* synthetic */ C2516g(V.InterfaceC2511b.a r2, S.C2057e.InterfaceC0196e r3) {
            r1 = this;
            r0 = 0
            r1.f23134a = r0
            r1.<init>()
            r1.f23135b = r2
            r1.f23136c = r3
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r7, java.lang.Object r8) {
            r6 = this;
            int r0 = r6.f23134a
            switch(r0) {
                case 0: goto L1f;
                default: goto L5;
            }
        L5:
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Integer r8 = (java.lang.Integer) r8
            r8.getClass()
            r8 = 1
            int r8 = com.apple.android.music.library3.librarypin.o.m(r8)
            java.lang.Object r0 = r6.f23135b
            O0.i r0 = (O0.i) r0
            java.lang.Object r6 = r6.f23136c
            java.lang.String r6 = (java.lang.String) r6
            D1.v.b(r6, r0, r7, r8)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L1f:
            r1 = r7
            O1.c r1 = (O1.c) r1
            O1.a r8 = (O1.a) r8
            long r2 = r8.f14391a
            int r7 = O1.a.h(r2)
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r7 == r0) goto L30
            goto L35
        L30:
            java.lang.String r7 = "LazyVerticalGrid's width should be bound by parent."
            R.d.a(r7)
        L35:
            long r7 = r8.f14391a
            int r2 = O1.a.h(r7)
            java.lang.Object r7 = r6.f23136c
            r0 = r7
            S.e$e r0 = (S.C2057e.InterfaceC0196e) r0
            float r7 = r0.a()
            int r7 = r1.x0(r7)
            java.lang.Object r6 = r6.f23135b
            V.b$a r6 = (V.InterfaceC2511b.a) r6
            java.util.ArrayList r6 = r6.a(r2, r7)
            int[] r3 = p042bi.v.L0(r6)
            int r6 = r3.length
            int[] r5 = new int[r6]
            O1.n r4 = O1.n.Ltr
            r0.c(r1, r2, r3, r4, r5)
            V.P r6 = new V.P
            r6.<init>(r3, r5)
            return r6
    }
}

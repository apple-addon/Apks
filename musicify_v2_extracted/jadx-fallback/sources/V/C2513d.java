package V;

/* JADX INFO: renamed from: V.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2513d implements V.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V.C2516g f23117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f23118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f23119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V.P f23120d;

    public C2513d(V.C2516g r3) {
            r2 = this;
            r2.<init>()
            r2.f23117a = r3
            r3 = 15
            r0 = 0
            long r0 = O1.b.b(r0, r0, r3)
            r2.f23118b = r0
            return
    }

    @Override // V.Q
    public final V.P a(W.W r9, long r10) {
            r8 = this;
            V.P r0 = r8.f23120d
            if (r0 == 0) goto L1c
            long r0 = r8.f23118b
            boolean r0 = O1.a.b(r0, r10)
            if (r0 == 0) goto L1c
            float r0 = r8.f23119c
            float r1 = r9.getDensity()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L1c
            V.P r8 = r8.f23120d
            kotlin.jvm.internal.l.d(r8)
            return r8
        L1c:
            r8.f23118b = r10
            float r0 = r9.getDensity()
            r8.f23119c = r0
            V.g r0 = r8.f23117a
            int r1 = O1.a.h(r10)
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r1 == r2) goto L30
            goto L35
        L30:
            java.lang.String r1 = "LazyVerticalGrid's width should be bound by parent."
            R.d.a(r1)
        L35:
            int r4 = O1.a.h(r10)
            java.lang.Object r10 = r0.f23136c
            r2 = r10
            S.e$e r2 = (S.C2057e.InterfaceC0196e) r2
            float r10 = r2.a()
            int r10 = r9.x0(r10)
            java.lang.Object r11 = r0.f23135b
            V.b$a r11 = (V.InterfaceC2511b.a) r11
            java.util.ArrayList r10 = r11.a(r4, r10)
            int[] r5 = p042bi.v.L0(r10)
            int r10 = r5.length
            int[] r7 = new int[r10]
            O1.n r6 = O1.n.Ltr
            r3 = r9
            r2.c(r3, r4, r5, r6, r7)
            V.P r9 = new V.P
            r9.<init>(r5, r7)
            r8.f23120d = r9
            return r9
    }
}

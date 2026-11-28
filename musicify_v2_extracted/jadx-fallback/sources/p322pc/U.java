package p322pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class U implements p308oi.q<p135g3.k, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f68435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f68436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f68437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.List<java.lang.Object> f68438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f68439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ H0.h f68440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f68441g;

    public U(float r1, int r2, java.util.ArrayList r3, java.util.List r4, int r5, H0.h r6, float r7) {
            r0 = this;
            r0.<init>()
            r0.f68435a = r1
            r0.f68436b = r2
            r0.f68437c = r3
            r0.f68438d = r4
            r0.f68439e = r5
            r0.f68440f = r6
            r0.f68441g = r7
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p135g3.k r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r7 = this;
            g3.k r8 = (p135g3.k) r8
            r4 = r9
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r10 = (java.lang.Number) r10
            r10.intValue()
            java.lang.String r9 = "$this$Column"
            kotlin.jvm.internal.l.g(r8, r9)
            X2.s$a r8 = X2.s.a.f25535a
            X2.s r0 = p135g3.B.h(r8)
            pc.T r9 = new pc.T
            H0.h r10 = r7.f68440f
            float r1 = r7.f68441g
            java.util.List<java.lang.Object> r2 = r7.f68438d
            int r3 = r7.f68439e
            r9.<init>(r2, r3, r10, r1)
            r10 = -909248948(0xffffffffc9cdf64c, float:-1687241.5)
            r1 = 1
            H0.h r3 = H0.i.c(r10, r1, r9, r4)
            r5 = 3072(0xc00, float:4.305E-42)
            r6 = 4
            r2 = 0
            p135g3.y.a(r0, r1, r2, r3, r4, r5, r6)
            r9 = 0
            float r10 = (float) r9
            float r0 = r7.f68435a
            int r10 = O1.f.a(r0, r10)
            if (r10 <= 0) goto L4c
            java.util.ArrayList r10 = r7.f68437c
            int r10 = p042bi.o.s(r10)
            int r7 = r7.f68436b
            if (r7 >= r10) goto L4c
            X2.s r7 = p135g3.B.d(r8, r0)
            p135g3.D.a(r7, r4, r9)
        L4c:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}

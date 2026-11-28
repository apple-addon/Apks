package p421uc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements p308oi.q<p135g3.z, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f76671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p254m3.a f76672c;

    public q(int r1, java.lang.String r2, p254m3.a r3) {
            r0 = this;
            r0.<init>()
            r0.f76670a = r1
            r0.f76671b = r2
            r0.f76672c = r3
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p135g3.z r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
            r8 = this;
            g3.z r9 = (p135g3.z) r9
            r4 = r10
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r11 = (java.lang.Number) r11
            r11.intValue()
            java.lang.String r10 = "$this$Row"
            kotlin.jvm.internal.l.g(r9, r10)
            X2.a r0 = new X2.a
            int r9 = r8.f76670a
            r0.<init>(r9)
            X2.s$a r9 = X2.s.a.f25535a
            X2.s r2 = p135g3.B.h(r9)
            r5 = r4
            X2.f r4 = new X2.f
            X2.F r9 = new X2.F
            m3.a r10 = r8.f76672c
            r9.<init>(r10)
            r4.<init>(r9)
            java.lang.String r1 = r8.f76671b
            r6 = 32768(0x8000, float:4.5918E-41)
            r7 = 8
            r3 = 0
            X2.D.a(r0, r1, r2, r3, r4, r5, r6, r7)
            r0 = r1
            l3.f r8 = p302oc.c.f67360e
            r9 = 4
            l3.f r2 = p302oc.c.a(r8, r10, r5, r9)
            r4 = r5
            r5 = 3072(0xc00, float:4.305E-42)
            r6 = 2
            r1 = 0
            r3 = 1
            p236l3.e.a(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}

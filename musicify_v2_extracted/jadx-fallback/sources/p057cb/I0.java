package p057cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p013ab.c f36722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p013ab.c, kotlin.Unit> f36723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f36724c;

    public I0(p013ab.c r1, p308oi.l<? super p013ab.c, kotlin.Unit> r2, p308oi.a<kotlin.Unit> r3) {
            r0 = this;
            r0.<init>()
            r0.f36722a = r1
            r0.f36723b = r2
            r0.f36724c = r3
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r8 = this;
            r5 = r9
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            r9 = r9 & 3
            r10 = 2
            if (r9 != r10) goto L19
            boolean r9 = r5.j()
            if (r9 != 0) goto L15
            goto L19
        L15:
            r5.I()
            goto L50
        L19:
            Ba.C r0 = Ba.C.f988a
            r9 = -211065049(0xfffffffff36b6727, float:-1.8650542E31)
            r5.P(r9)
            ab.c r9 = r8.f36722a
            boolean r10 = r5.O(r9)
            oi.l<ab.c, kotlin.Unit> r1 = r8.f36723b
            boolean r2 = r5.O(r1)
            r10 = r10 | r2
            java.lang.Object r2 = r5.A()
            if (r10 != 0) goto L38
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r10) goto L41
        L38:
            cb.H0 r2 = new cb.H0
            r10 = 0
            r2.<init>(r9, r10, r1)
            r5.t(r2)
        L41:
            oi.a r2 = (p308oi.a) r2
            r5.J()
            r6 = 24576(0x6000, float:3.4438E-41)
            r7 = 5
            r1 = 0
            r3 = 0
            oi.a<kotlin.Unit> r4 = r8.f36724c
            r0.a(r1, r2, r3, r4, r5, r6, r7)
        L50:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}

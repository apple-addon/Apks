package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class B implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f19346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f19347b;

    public B(p308oi.a<kotlin.Unit> r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f19346a = r1
            r0.f19347b = r2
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
            goto L35
        L19:
            Sb.A r9 = new Sb.A
            boolean r10 = r8.f19347b
            oi.a<kotlin.Unit> r0 = r8.f19346a
            r9.<init>(r0, r10)
            r10 = 1557644008(0x5cd7c2e8, float:4.8585137E17)
            r0 = 1
            H0.h r0 = H0.i.c(r10, r0, r9, r5)
            r6 = 6
            r7 = 12
            oi.a<kotlin.Unit> r1 = r8.f19346a
            r2 = 0
            r3 = 0
            Sb.C2208i.a(r0, r1, r2, r3, r5, r6, r7)
        L35:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}

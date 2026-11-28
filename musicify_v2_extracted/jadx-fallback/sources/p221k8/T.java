package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<Ba.C.d> f62172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f62173b;

    public T(java.util.List<Ba.C.d> r1, p308oi.a<kotlin.Unit> r2) {
            r0 = this;
            r0.<init>()
            r0.f62172a = r1
            r0.f62173b = r2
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
            goto L28
        L19:
            Ba.C r0 = Ba.C.f988a
            r3 = 0
            r4 = 0
            java.util.List<Ba.C$d> r1 = r8.f62172a
            oi.a<kotlin.Unit> r2 = r8.f62173b
            r6 = 24576(0x6000, float:3.4438E-41)
            r7 = 12
            r0.a(r1, r2, r3, r4, r5, r6, r7)
        L28:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}

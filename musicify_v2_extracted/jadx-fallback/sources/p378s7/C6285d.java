package p378s7;

/* JADX INFO: renamed from: s7.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6285d implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<Ba.C.d> f75359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f75360b;

    public C6285d(java.util.List r1, p308oi.a r2) {
            r0 = this;
            r0.<init>()
            r0.f75359a = r1
            r0.f75360b = r2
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
            goto L27
        L19:
            Ba.C r0 = Ba.C.f988a
            r6 = 24576(0x6000, float:3.4438E-41)
            r7 = 0
            java.util.List<Ba.C$d> r1 = r8.f75359a
            oi.a<kotlin.Unit> r2 = r8.f75360b
            r3 = 0
            r4 = 0
            r0.a(r1, r2, r3, r4, r5, r6, r7)
        L27:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}

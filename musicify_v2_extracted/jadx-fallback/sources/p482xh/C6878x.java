package p482xh;

/* JADX INFO: renamed from: xh.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6878x extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f84110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p482xh.P<java.lang.Object> f84111b;

    public C6878x(H0.h r1, p482xh.P r2) {
            r0 = this;
            r0.f84110a = r1
            r0.f84111b = r2
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
            r1 = this;
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r3 = r3 & 11
            r0 = 2
            if (r3 != r0) goto L18
            boolean r3 = r2.j()
            if (r3 != 0) goto L14
            goto L18
        L14:
            r2.I()
            goto L26
        L18:
            xh.P<java.lang.Object> r3 = r1.f84111b
            w0.W4 r3 = r3.f83966b
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            H0.h r1 = r1.f84110a
            r1.invoke(r3, r2, r0)
        L26:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}

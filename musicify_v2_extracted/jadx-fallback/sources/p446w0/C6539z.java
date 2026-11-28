package p446w0;

/* JADX INFO: renamed from: w0.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6539z implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f80013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f80014b;

    public C6539z(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f80013a = r1
            r0.f80014b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r5, java.lang.Integer r6) {
            r4 = this;
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            r0 = r6 & 3
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L11
            r0 = r3
            goto L12
        L11:
            r0 = r2
        L12:
            r6 = r6 & r3
            boolean r6 = r5.s(r6, r0)
            if (r6 == 0) goto L27
            O0.i$a r6 = O0.i.a.f14365a
            float r0 = r4.f80013a
            float r4 = r4.f80014b
            O0.i r4 = S.C2062f1.p(r6, r0, r4)
            S.C2076l.a(r4, r5, r2)
            goto L2a
        L27:
            r5.I()
        L2a:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}

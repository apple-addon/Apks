package p322pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f68526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p263mc.InterfaceC5482a f68527b;

    public r(float r1, p263mc.InterfaceC5482a r2) {
            r0 = this;
            r0.<init>()
            r0.f68526a = r1
            r0.f68527b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
            r1 = this;
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r3 = r3 & 3
            r0 = 2
            if (r3 != r0) goto L18
            boolean r3 = r2.j()
            if (r3 != 0) goto L14
            goto L18
        L14:
            r2.I()
            goto L20
        L18:
            r3 = 0
            float r0 = r1.f68526a
            mc.a r1 = r1.f68527b
            p322pc.I.a(r0, r1, r2, r3)
        L20:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}

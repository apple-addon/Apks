package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0 implements p308oi.l<p133g1.b, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p024b0.U0 f34182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p311p0.p0 f34183b;

    public C0(p024b0.U0 r1, p311p0.p0 r2) {
            r0 = this;
            r0.<init>()
            r0.f34182a = r1
            r0.f34183b = r2
            return
    }

    @Override // p308oi.l
    public final java.lang.Boolean invoke(p133g1.b r3) {
            r2 = this;
            g1.b r3 = (p133g1.b) r3
            android.view.KeyEvent r3 = r3.f58485a
            b0.U0 r0 = r2.f34182a
            b0.G0 r0 = r0.a()
            b0.G0 r1 = p024b0.G0.Selection
            if (r0 != r1) goto L23
            int r0 = r3.getKeyCode()
            r1 = 4
            if (r0 != r1) goto L23
            int r3 = p133g1.c.j(r3)
            r0 = 1
            if (r3 != r0) goto L23
            p0.p0 r2 = r2.f34183b
            r3 = 0
            r2.g(r3)
            goto L24
        L23:
            r0 = 0
        L24:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            return r2
    }
}

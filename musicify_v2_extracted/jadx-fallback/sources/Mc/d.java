package Mc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends p103ed.i<Ic.f, Kc.v<?>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Kc.m f12425d;

    @Override // p103ed.i
    public final int b(Kc.v<?> r1) {
            r0 = this;
            Kc.v r1 = (Kc.v) r1
            if (r1 != 0) goto L6
            r0 = 1
            return r0
        L6:
            int r0 = r1.getSize()
            return r0
    }

    @Override // p103ed.i
    public final void c(Ic.f r1, Kc.v<?> r2) {
            r0 = this;
            Ic.f r1 = (Ic.f) r1
            Kc.v r2 = (Kc.v) r2
            Kc.m r0 = r0.f12425d
            if (r0 == 0) goto L10
            if (r2 == 0) goto L10
            Kc.y r0 = r0.f10854e
            r1 = 1
            r0.a(r2, r1)
        L10:
            return
    }
}

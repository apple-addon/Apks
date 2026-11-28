package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f5788a = 0.0f;

    static {
            float r0 = android.view.ViewConfiguration.getScrollFriction()
            H.e1.f5788a = r0
            return
    }

    public static final I.InterfaceC1274y a(p506z0.InterfaceC6988n r3) {
            z0.E1 r0 = p312p1.C5675o0.f67966h
            java.lang.Object r0 = r3.y(r0)
            O1.c r0 = (O1.c) r0
            float r1 = r0.getDensity()
            boolean r1 = r3.d(r1)
            java.lang.Object r2 = r3.A()
            if (r1 != 0) goto L1a
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L27
        L1a:
            H.d1 r1 = new H.d1
            r1.<init>(r0)
            I.z r2 = new I.z
            r2.<init>(r1)
            r3.t(r2)
        L27:
            I.y r2 = (I.InterfaceC1274y) r2
            return r2
    }
}

package S;

/* JADX INFO: renamed from: S.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2068h1 implements p252m1.InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S.C2068h1 f18779a = null;

    static {
            S.h1 r0 = new S.h1
            r0.<init>()
            S.C2068h1.f18779a = r0
            return
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r2, java.util.List<? extends p252m1.Z> r3, long r4) {
            r1 = this;
            boolean r1 = O1.a.f(r4)
            r3 = 0
            if (r1 == 0) goto Lc
            int r1 = O1.a.h(r4)
            goto Ld
        Lc:
            r1 = r3
        Ld:
            boolean r0 = O1.a.e(r4)
            if (r0 == 0) goto L17
            int r3 = O1.a.g(r4)
        L17:
            I.e1 r4 = new I.e1
            r5 = 2
            r4.<init>(r5)
            bi.y r5 = p042bi.y.f36259a
            m1.b0 r1 = r2.G0(r1, r3, r5, r4)
            return r1
    }
}

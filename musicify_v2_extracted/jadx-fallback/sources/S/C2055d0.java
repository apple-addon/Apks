package S;

/* JADX INFO: renamed from: S.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2055d0 implements S.InterfaceC2050b1, S.InterfaceC2052c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S.C2055d0 f18729a = null;

    static {
            S.d0 r0 = new S.d0
            r0.<init>()
            S.C2055d0.f18729a = r0
            return
    }

    @Override // S.InterfaceC2050b1
    public final O0.i a(O0.i r5, float r6, boolean r7) {
            r4 = this;
            double r0 = (double) r6
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L8
            goto Ld
        L8:
            java.lang.String r4 = "invalid weight; must be greater than zero"
            T.a.a(r4)
        Ld:
            S.x0 r4 = new S.x0
            r7 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r0 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r0 <= 0) goto L17
            r6 = r7
        L17:
            r7 = 1
            r4.<init>(r6, r7)
            O0.i r4 = r5.d1(r4)
            return r4
    }

    @Override // S.InterfaceC2050b1
    public final O0.i b(O0.i r1) {
            r0 = this;
            m1.o r0 = p252m1.C5435b.f64951a
            S.D1 r1 = new S.D1
            r1.<init>(r0)
            return r1
    }
}

package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B implements S.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S.B f18549a = null;

    static {
            S.B r0 = new S.B
            r0.<init>()
            S.B.f18549a = r0
            return
    }

    @Override // S.A
    public final O0.i a(float r5, boolean r6) {
            r4 = this;
            double r0 = (double) r5
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L8
            goto Ld
        L8:
            java.lang.String r4 = "invalid weight; must be greater than zero"
            T.a.a(r4)
        Ld:
            S.x0 r4 = new S.x0
            r0 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r1 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r1 <= 0) goto L17
            r5 = r0
        L17:
            r4.<init>(r5, r6)
            return r4
    }

    @Override // S.A
    public final O0.i b(O0.i r1, O0.e.a r2) {
            r0 = this;
            S.e0 r0 = new S.e0
            r0.<init>(r2)
            O0.i r0 = r1.d1(r0)
            return r0
    }
}

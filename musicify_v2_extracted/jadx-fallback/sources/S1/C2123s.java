package S1;

/* JADX INFO: renamed from: S1.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2123s implements p252m1.InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ S1.L f19078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O1.n f19079b;

    /* JADX INFO: renamed from: S1.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final S1.C2123s.a f19080a = null;

        static {
                S1.s$a r0 = new S1.s$a
                r1 = 1
                r0.<init>(r1)
                S1.C2123s.a.f19080a = r0
                return
        }

        @Override // p308oi.l
        public final /* bridge */ /* synthetic */ kotlin.Unit invoke(m1.y0.a r1) {
                r0 = this;
                m1.y0$a r1 = (m1.y0.a) r1
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public C2123s(S1.L r1, O1.n r2) {
            r0 = this;
            r0.<init>()
            r0.f19078a = r1
            r0.f19079b = r2
            return
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r1, java.util.List<? extends p252m1.Z> r2, long r3) {
            r0 = this;
            S1.L r2 = r0.f19078a
            O1.n r0 = r0.f19079b
            r2.setParentLayoutDirection(r0)
            bi.y r0 = p042bi.y.f36259a
            r2 = 0
            S1.s$a r3 = S1.C2123s.a.f19080a
            m1.b0 r0 = r1.G0(r2, r2, r0, r3)
            return r0
    }
}

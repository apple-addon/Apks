package p291o1;

/* JADX INFO: renamed from: o1.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5576m0 implements p291o1.r0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p291o1.C5576m0.a f66783b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p291o1.InterfaceC5572k0 f66784a;

    /* JADX INFO: renamed from: o1.m0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<p291o1.C5576m0, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p291o1.C5576m0.a f66785a = null;

        static {
                o1.m0$a r0 = new o1.m0$a
                r1 = 1
                r0.<init>(r1)
                p291o1.C5576m0.a.f66785a = r0
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(p291o1.C5576m0 r1) {
                r0 = this;
                o1.m0 r1 = (p291o1.C5576m0) r1
                boolean r0 = r1.Z0()
                if (r0 == 0) goto Ld
                o1.k0 r0 = r1.f66784a
                r0.u0()
            Ld:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            o1.m0$a r0 = p291o1.C5576m0.a.f66785a
            p291o1.C5576m0.f66783b = r0
            return
    }

    public C5576m0(p291o1.InterfaceC5572k0 r1) {
            r0 = this;
            r0.<init>()
            r0.f66784a = r1
            return
    }

    @Override // p291o1.r0
    public final boolean Z0() {
            r0 = this;
            o1.k0 r0 = r0.f66784a
            O0.i$c r0 = r0.g()
            boolean r0 = r0.f14366H
            return r0
    }
}

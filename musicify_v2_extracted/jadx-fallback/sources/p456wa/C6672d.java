package p456wa;

/* JADX INFO: renamed from: wa.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6672d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f82053a = null;

    /* JADX INFO: renamed from: wa.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<O0.i, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p456wa.C6672d.a f82054a = null;

        static {
                wa.d$a r0 = new wa.d$a
                r0.<init>()
                p456wa.C6672d.a.f82054a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(O0.i r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r1 = this;
                O0.i r2 = (O0.i) r2
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r1 = r4.intValue()
                java.lang.String r4 = "modifier"
                kotlin.jvm.internal.l.g(r2, r4)
                r4 = r1 & 6
                if (r4 != 0) goto L1d
                boolean r4 = r3.O(r2)
                if (r4 == 0) goto L1b
                r4 = 4
                goto L1c
            L1b:
                r4 = 2
            L1c:
                r1 = r1 | r4
            L1d:
                r4 = r1 & 19
                r0 = 18
                if (r4 != r0) goto L2e
                boolean r4 = r3.j()
                if (r4 != 0) goto L2a
                goto L2e
            L2a:
                r3.I()
                goto L33
            L2e:
                r1 = r1 & 14
                p456wa.H0.a(r2, r3, r1)
            L33:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    static {
            wa.d$a r0 = p456wa.C6672d.a.f82054a
            H0.h r1 = new H0.h
            r2 = 1377067094(0x52146056, float:1.5931785E11)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p456wa.C6672d.f82053a = r1
            return
    }
}

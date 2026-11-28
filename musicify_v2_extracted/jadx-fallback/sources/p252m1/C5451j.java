package p252m1;

/* JADX INFO: renamed from: m1.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5451j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f64976a = null;

    /* JADX INFO: renamed from: m1.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p252m1.C5451j.a f64977a = null;

        static {
                m1.j$a r0 = new m1.j$a
                r1 = 2
                r0.<init>(r1)
                p252m1.C5451j.a.f64977a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r2 = this;
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r2 = r4.intValue()
                r4 = r2 & 3
                r0 = 2
                r1 = 1
                if (r4 == r0) goto L10
                r4 = r1
                goto L11
            L10:
                r4 = 0
            L11:
                r2 = r2 & r1
                boolean r2 = r3.s(r2, r4)
                if (r2 == 0) goto L19
                goto L1c
            L19:
                r3.I()
            L1c:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    static {
            H0.h r0 = new H0.h
            r1 = 0
            m1.j$a r2 = p252m1.C5451j.a.f64977a
            r3 = 641200809(0x2637f2a9, float:6.3819745E-16)
            r0.<init>(r3, r2, r1)
            p252m1.C5451j.f64976a = r0
            return
    }
}

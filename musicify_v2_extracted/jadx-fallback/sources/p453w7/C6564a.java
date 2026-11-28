package p453w7;

/* JADX INFO: renamed from: w7.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6564a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f80443a = null;

    /* JADX INFO: renamed from: w7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0864a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p453w7.C6564a.C0864a f80444a = null;

        static {
                w7.a$a r0 = new w7.a$a
                r0.<init>()
                p453w7.C6564a.C0864a.f80444a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r1, java.lang.Integer r2) {
                r0 = this;
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                java.lang.Number r2 = (java.lang.Number) r2
                int r0 = r2.intValue()
                r0 = r0 & 3
                r2 = 2
                if (r0 != r2) goto L18
                boolean r0 = r1.j()
                if (r0 != 0) goto L14
                goto L18
            L14:
                r1.I()
                goto L1c
            L18:
                r0 = 0
                p453w7.C.d(r1, r0)
            L1c:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            w7.a$a r0 = p453w7.C6564a.C0864a.f80444a
            H0.h r1 = new H0.h
            r2 = 1199567168(0x477ff140, float:65521.25)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p453w7.C6564a.f80443a = r1
            return
    }
}

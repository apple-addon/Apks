package p446w0;

/* JADX INFO: renamed from: w0.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6491s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f79711a = null;

    /* JADX INFO: renamed from: w0.s0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p446w0.C6491s0.a f79712a = null;

        static {
                w0.s0$a r0 = new w0.s0$a
                r0.<init>()
                p446w0.C6491s0.a.f79712a = r0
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
            w0.s0$a r0 = p446w0.C6491s0.a.f79712a
            H0.h r1 = new H0.h
            r2 = -91331245(0xfffffffffa8e6553, float:-3.6968063E35)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p446w0.C6491s0.f79711a = r1
            return
    }
}

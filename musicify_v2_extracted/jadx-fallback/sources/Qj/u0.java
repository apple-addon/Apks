package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface u0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final E5.c f16218a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Qj.v0 f16219b = null;

        static {
                E5.c r0 = new E5.c
                r1 = 3
                r0.<init>(r1)
                Qj.u0.a.f16218a = r0
                Qj.v0 r0 = new Qj.v0
                r0.<init>()
                Qj.u0.a.f16219b = r0
                return
        }

        public static Qj.w0 a(int r2) {
                r2 = r2 & 1
                if (r2 == 0) goto L7
                r0 = 0
                goto L9
            L7:
                r0 = 5000(0x1388, double:2.4703E-320)
            L9:
                Qj.w0 r2 = new Qj.w0
                r2.<init>(r0)
                return r2
        }
    }

    Qj.InterfaceC1832g<Qj.s0> b(Qj.x0<java.lang.Integer> r1);
}

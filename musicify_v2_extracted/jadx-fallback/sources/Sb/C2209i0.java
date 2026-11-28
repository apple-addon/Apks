package Sb;

/* JADX INFO: renamed from: Sb.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2209i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f20201a = null;

    /* JADX INFO: renamed from: Sb.i0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Sb.C2209i0.a f20202a = null;

        static {
                Sb.i0$a r0 = new Sb.i0$a
                r0.<init>()
                Sb.C2209i0.a.f20202a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r7 = this;
                r4 = r8
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r9 = (java.lang.Number) r9
                int r7 = r9.intValue()
                r7 = r7 & 3
                r8 = 2
                if (r7 != r8) goto L19
                boolean r7 = r4.j()
                if (r7 != 0) goto L15
                goto L19
            L15:
                r4.I()
                goto L24
            L19:
                Ba.C r0 = Ba.C.f988a
                r2 = 0
                r3 = 0
                r1 = 0
                r5 = 3072(0xc00, float:4.305E-42)
                r6 = 7
                r0.o(r1, r2, r3, r4, r5, r6)
            L24:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    static {
            Sb.i0$a r0 = Sb.C2209i0.a.f20202a
            H0.h r1 = new H0.h
            r2 = -472711964(0xffffffffe3d2fce4, float:-7.784078E21)
            r3 = 0
            r1.<init>(r2, r0, r3)
            Sb.C2209i0.f20201a = r1
            return
    }
}

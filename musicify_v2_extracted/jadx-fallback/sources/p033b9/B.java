package p033b9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f35402a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b9.B.a f35403a = null;

        static {
                b9.B$a r0 = new b9.B$a
                r0.<init>()
                b9.B.a.f35403a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r1 = this;
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                java.lang.Number r3 = (java.lang.Number) r3
                int r1 = r3.intValue()
                r1 = r1 & 3
                r3 = 2
                if (r1 != r3) goto L18
                boolean r1 = r2.j()
                if (r1 != 0) goto L14
                goto L18
            L14:
                r2.I()
                goto L24
            L18:
                r1 = 2132018090(0x7f1403aa, float:1.9674477E38)
                java.lang.String r1 = O1.q.s(r2, r1)
                r3 = 0
                r0 = 0
                p011a9.u.a(r0, r3, r1, r2)
            L24:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    static {
            b9.B$a r0 = b9.B.a.f35403a
            H0.h r1 = new H0.h
            r2 = -982247325(0xffffffffc5741863, float:-3905.5242)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p033b9.B.f35402a = r1
            return
    }
}

package p033b9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f35406a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b9.D.a f35407a = null;

        static {
                b9.D$a r0 = new b9.D$a
                r0.<init>()
                b9.D.a.f35407a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.A r1, p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r0 = this;
                S.A r1 = (S.A) r1
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                java.lang.Number r3 = (java.lang.Number) r3
                int r0 = r3.intValue()
                java.lang.String r3 = "$this$FlowScaffold"
                kotlin.jvm.internal.l.g(r1, r3)
                r0 = r0 & 17
                r1 = 16
                if (r0 != r1) goto L20
                boolean r0 = r2.j()
                if (r0 != 0) goto L1c
                goto L20
            L1c:
                r2.I()
                goto L2c
            L20:
                r0 = 2132018086(0x7f1403a6, float:1.9674469E38)
                java.lang.String r0 = O1.q.s(r2, r0)
                r1 = 0
                r3 = 0
                p011a9.u.a(r3, r1, r0, r2)
            L2c:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            b9.D$a r0 = b9.D.a.f35407a
            H0.h r1 = new H0.h
            r2 = -952624576(0xffffffffc7381a40, float:-47130.25)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p033b9.D.f35406a = r1
            return
    }
}

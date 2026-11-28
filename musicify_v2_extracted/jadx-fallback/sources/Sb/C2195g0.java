package Sb;

/* JADX INFO: renamed from: Sb.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2195g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f20167a = null;

    /* JADX INFO: renamed from: Sb.g0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Sb.C2195g0.a f20168a = null;

        static {
                Sb.g0$a r0 = new Sb.g0$a
                r0.<init>()
                Sb.C2195g0.a.f20168a = r0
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
                if (r0 != r2) goto L17
                boolean r0 = r1.j()
                if (r0 != 0) goto L14
                goto L17
            L14:
                r1.I()
            L17:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            Sb.g0$a r0 = Sb.C2195g0.a.f20168a
            H0.h r1 = new H0.h
            r2 = -1424216842(0xffffffffab1c2cf6, float:-5.548473E-13)
            r3 = 0
            r1.<init>(r2, r0, r3)
            Sb.C2195g0.f20167a = r1
            return
    }
}

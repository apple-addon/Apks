package X8;

/* JADX INFO: renamed from: X8.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C2717a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f25973a = null;

    /* JADX INFO: renamed from: X8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0270a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final X8.C2717a.C0270a f25974a = null;

        static {
                X8.a$a r0 = new X8.a$a
                r0.<init>()
                X8.C2717a.C0270a.f25974a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r8 = this;
                r5 = r9
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r10 = (java.lang.Number) r10
                int r8 = r10.intValue()
                r8 = r8 & 3
                r9 = 2
                if (r8 != r9) goto L19
                boolean r8 = r5.j()
                if (r8 != 0) goto L15
                goto L19
            L15:
                r5.I()
                goto L26
            L19:
                Ba.C r0 = Ba.C.f988a
                r3 = 0
                r4 = 0
                r1 = 0
                r2 = 0
                r6 = 24576(0x6000, float:3.4438E-41)
                r7 = 15
                r0.a(r1, r2, r3, r4, r5, r6, r7)
            L26:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    static {
            X8.a$a r0 = X8.C2717a.C0270a.f25974a
            H0.h r1 = new H0.h
            r2 = 1106342489(0x41f17259, float:30.180834)
            r3 = 0
            r1.<init>(r2, r0, r3)
            X8.C2717a.f25973a = r1
            return
    }
}

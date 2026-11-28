package p033b9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f35408a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b9.E.a f35409a = null;

        static {
                b9.E$a r0 = new b9.E$a
                r0.<init>()
                b9.E.a.f35409a = r0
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
            b9.E$a r0 = b9.E.a.f35409a
            H0.h r1 = new H0.h
            r2 = -487197698(0xffffffffe2f5f3fe, float:-2.2685169E21)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p033b9.E.f35408a = r1
            return
    }
}

package p263mc;

/* JADX INFO: renamed from: mc.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5497p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f65406a = null;

    /* JADX INFO: renamed from: mc.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p263mc.C5497p.a f65407a = null;

        static {
                mc.p$a r0 = new mc.p$a
                r0.<init>()
                p263mc.C5497p.a.f65407a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r6 = this;
                U.d r7 = (U.InterfaceC2404d) r7
                r3 = r8
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r9 = (java.lang.Number) r9
                int r6 = r9.intValue()
                java.lang.String r8 = "$this$item"
                kotlin.jvm.internal.l.g(r7, r8)
                r6 = r6 & 17
                r7 = 16
                if (r6 != r7) goto L21
                boolean r6 = r3.j()
                if (r6 != 0) goto L1d
                goto L21
            L1d:
                r3.I()
                goto L31
            L21:
                Ba.C r0 = Ba.C.f988a
                r6 = 2132017641(0x7f1401e9, float:1.9673566E38)
                java.lang.String r1 = O1.q.s(r3, r6)
                r2 = 0
                r4 = 384(0x180, float:5.38E-43)
                r5 = 2
                r0.d(r1, r2, r3, r4, r5)
            L31:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    static {
            mc.p$a r0 = p263mc.C5497p.a.f65407a
            H0.h r1 = new H0.h
            r2 = 1810697086(0x6bed0b7e, float:5.7313938E26)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p263mc.C5497p.f65406a = r1
            return
    }
}

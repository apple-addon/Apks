package p057cb;

/* JADX INFO: renamed from: cb.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3152b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f36901a = null;

    /* JADX INFO: renamed from: cb.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p057cb.C3152b.a f36902a = null;

        static {
                cb.b$a r0 = new cb.b$a
                r0.<init>()
                p057cb.C3152b.a.f36902a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
                r25 = this;
                r21 = r26
                z0.n r21 = (p506z0.InterfaceC6988n) r21
                r0 = r27
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                r0 = r0 & 3
                r1 = 2
                if (r0 != r1) goto L1c
                boolean r0 = r21.j()
                if (r0 != 0) goto L18
                goto L1c
            L18:
                r21.I()
                goto L41
            L1c:
                r23 = 0
                r24 = 262142(0x3fffe, float:3.67339E-40)
                java.lang.String r0 = "@"
                r1 = 0
                r2 = 0
                r4 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r22 = 6
                p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            L41:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            cb.b$a r0 = p057cb.C3152b.a.f36902a
            H0.h r1 = new H0.h
            r2 = 1645202564(0x620fcc84, float:6.631553E20)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p057cb.C3152b.f36901a = r1
            return
    }
}

package p446w0;

/* JADX INFO: renamed from: w0.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6505u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f79792a = null;

    /* JADX INFO: renamed from: w0.u0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<p446w0.N4, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p446w0.C6505u0.a f79793a = null;

        static {
                w0.u0$a r0 = new w0.u0$a
                r0.<init>()
                p446w0.C6505u0.a.f79793a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(p446w0.N4 r16, p506z0.InterfaceC6988n r17, java.lang.Integer r18) {
                r15 = this;
                r0 = r16
                w0.N4 r0 = (p446w0.N4) r0
                r13 = r17
                z0.n r13 = (p506z0.InterfaceC6988n) r13
                r15 = r18
                java.lang.Number r15 = (java.lang.Number) r15
                int r15 = r15.intValue()
                r1 = r15 & 6
                if (r1 != 0) goto L1e
                boolean r1 = r13.O(r0)
                if (r1 == 0) goto L1c
                r1 = 4
                goto L1d
            L1c:
                r1 = 2
            L1d:
                r15 = r15 | r1
            L1e:
                r1 = r15 & 19
                r2 = 18
                if (r1 == r2) goto L26
                r1 = 1
                goto L27
            L26:
                r1 = 0
            L27:
                r2 = r15 & 1
                boolean r1 = r13.s(r2, r1)
                if (r1 == 0) goto L41
                r14 = r15 & 14
                r5 = 0
                r7 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r9 = 0
                r11 = 0
                p446w0.C6427i5.c(r0, r1, r2, r3, r5, r7, r9, r11, r13, r14)
                goto L44
            L41:
                r13.I()
            L44:
                kotlin.Unit r15 = kotlin.Unit.f62964a
                return r15
        }
    }

    static {
            w0.u0$a r0 = p446w0.C6505u0.a.f79793a
            H0.h r1 = new H0.h
            r2 = -1548712596(0xffffffffa3b0856c, float:-1.9138465E-17)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p446w0.C6505u0.f79792a = r1
            return
    }
}

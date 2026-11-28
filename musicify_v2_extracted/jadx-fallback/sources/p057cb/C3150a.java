package p057cb;

/* JADX INFO: renamed from: cb.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3150a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f36889a = null;

    /* JADX INFO: renamed from: cb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0449a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p057cb.C3150a.C0449a f36890a = null;

        static {
                cb.a$a r0 = new cb.a$a
                r0.<init>()
                p057cb.C3150a.C0449a.f36890a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r7 = this;
                r5 = r8
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r9 = (java.lang.Number) r9
                int r7 = r9.intValue()
                r7 = r7 & 3
                r8 = 2
                if (r7 != r8) goto L19
                boolean r7 = r5.j()
                if (r7 != 0) goto L15
                goto L19
            L15:
                r5.I()
                goto L28
            L19:
                r7 = 2132019467(0x7f14090b, float:1.967727E38)
                java.lang.String r1 = O1.q.s(r5, r7)
                r0 = 0
                r6 = 0
                r2 = 0
                r3 = 0
                p014ac.g.a(r0, r1, r2, r3, r5, r6)
            L28:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    static {
            cb.a$a r0 = p057cb.C3150a.C0449a.f36890a
            H0.h r1 = new H0.h
            r2 = 1578188229(0x5e113dc5, float:2.6164344E18)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p057cb.C3150a.f36889a = r1
            return
    }
}

package p057cb;

/* JADX INFO: renamed from: cb.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3160f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f36979a = null;

    /* JADX INFO: renamed from: cb.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p057cb.C3160f.a f36980a = null;

        static {
                cb.f$a r0 = new cb.f$a
                r0.<init>()
                p057cb.C3160f.a.f36980a = r0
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
                goto L30
            L19:
                r8 = 2131231514(0x7f08031a, float:1.8079111E38)
                r9 = 6
                Z0.c r0 = p411u1.c.a(r8, r5, r9)
                r8 = 2131099777(0x7f060081, float:1.7811917E38)
                long r3 = p411u1.a.a(r5, r8)
                r6 = 56
                r7 = 4
                r1 = 0
                r2 = 0
                p446w0.R1.b(r0, r1, r2, r3, r5, r6, r7)
            L30:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    static {
            cb.f$a r0 = p057cb.C3160f.a.f36980a
            H0.h r1 = new H0.h
            r2 = -40917671(0xfffffffffd8fa559, float:-2.3867267E37)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p057cb.C3160f.f36979a = r1
            return
    }
}

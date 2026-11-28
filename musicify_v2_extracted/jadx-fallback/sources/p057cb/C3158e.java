package p057cb;

/* JADX INFO: renamed from: cb.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3158e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f36970a = null;

    /* JADX INFO: renamed from: cb.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p057cb.C3158e.a f36971a = null;

        static {
                cb.e$a r0 = new cb.e$a
                r0.<init>()
                p057cb.C3158e.a.f36971a = r0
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
                goto L34
            L19:
                b1.d r0 = p350r0.a.a()
                r8 = 2132017761(0x7f140261, float:1.967381E38)
                java.lang.String r1 = O1.q.s(r5, r8)
                z0.E1 r8 = Rb.n.f17009d
                java.lang.Object r8 = r5.y(r8)
                bc.a r8 = (p036bc.a) r8
                long r3 = r8.l
                r2 = 0
                r6 = 0
                r7 = 4
                p446w0.R1.c(r0, r1, r2, r3, r5, r6, r7)
            L34:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    static {
            cb.e$a r0 = p057cb.C3158e.a.f36971a
            H0.h r1 = new H0.h
            r2 = -63531751(0xfffffffffc369519, float:-3.7920884E36)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p057cb.C3158e.f36970a = r1
            return
    }
}

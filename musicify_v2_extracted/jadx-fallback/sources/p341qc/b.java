package p341qc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f74164a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final qc.b.a f74165a = null;

        static {
                qc.b$a r0 = new qc.b$a
                r0.<init>()
                qc.b.a.f74165a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
                r12 = this;
                r9 = r13
                z0.n r9 = (p506z0.InterfaceC6988n) r9
                java.lang.Number r14 = (java.lang.Number) r14
                int r12 = r14.intValue()
                r12 = r12 & 3
                r13 = 2
                if (r12 != r13) goto L1a
                boolean r12 = r9.j()
                if (r12 != 0) goto L15
                goto L1a
            L15:
                r9.I()
                goto Laf
            L1a:
                mc.O r12 = p263mc.O.f65263a
                r12.getClass()
                Qj.l0 r12 = p263mc.O.f65273k
                z0.t0 r12 = C4.f.c(r12, r9)
                java.lang.Object r13 = r12.getValue()
                mc.O$d r13 = (mc.O.d) r13
                java.lang.String r13 = r13.f65284a
                java.lang.String r14 = ""
                if (r13 != 0) goto L33
                r1 = r14
                goto L34
            L33:
                r1 = r13
            L34:
                java.lang.Object r13 = r12.getValue()
                mc.O$d r13 = (mc.O.d) r13
                java.lang.String r2 = r13.f65285b
                java.lang.Object r13 = r12.getValue()
                mc.O$d r13 = (mc.O.d) r13
                java.lang.String r13 = r13.f65288e
                if (r13 != 0) goto L48
                r3 = r14
                goto L49
            L48:
                r3 = r13
            L49:
                java.lang.Object r13 = r12.getValue()
                mc.O$d r13 = (mc.O.d) r13
                boolean r4 = r13.f65292i
                java.lang.Object r13 = r12.getValue()
                mc.O$d r13 = (mc.O.d) r13
                mc.O$c r5 = r13.f65294k
                java.lang.Object r13 = r12.getValue()
                mc.O$d r13 = (mc.O.d) r13
                boolean r6 = r13.l
                java.lang.Object r12 = r12.getValue()
                mc.O$d r12 = (mc.O.d) r12
                boolean r7 = r12.f65295m
                z0.E1 r12 = X2.j.f25516a
                java.lang.Object r13 = r9.y(r12)
                O1.h r13 = (O1.h) r13
                long r13 = r13.f14399a
                float r13 = O1.h.c(r13)
                float r14 = p302oc.b.f67340i
                int r13 = O1.f.a(r13, r14)
                if (r13 >= 0) goto L82
                float r13 = p302oc.b.f67335d
                goto L84
            L82:
                float r13 = p302oc.b.f67334c
            L84:
                java.lang.Object r12 = r9.y(r12)
                O1.h r12 = (O1.h) r12
                long r10 = r12.f14399a
                float r12 = O1.h.b(r10)
                O1.f r14 = new O1.f
                r14.<init>(r12)
                O1.f r12 = new O1.f
                r12.<init>(r13)
                java.lang.Comparable r12 = com.apple.android.music.library3.librarypin.o.k(r14, r12)
                O1.f r12 = (O1.f) r12
                Qb.a r13 = Qb.a.f15781a
                r13.getClass()
                boolean r8 = Qb.a.h()
                r10 = 0
                float r0 = r12.f14397a
                p341qc.r.b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            Laf:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    static {
            qc.b$a r0 = qc.b.a.f74165a
            H0.h r1 = new H0.h
            r2 = -888781099(0xffffffffcb0646d5, float:-8799957.0)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p341qc.b.f74164a = r1
            return
    }
}

package p281nc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f65854a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<p263mc.InterfaceC5482a, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final nc.o.a f65855a = null;

        static {
                nc.o$a r0 = new nc.o$a
                r0.<init>()
                nc.o.a.f65855a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(p263mc.InterfaceC5482a r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r6 = this;
                r0 = r7
                mc.a r0 = (p263mc.InterfaceC5482a) r0
                r3 = r8
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r9 = (java.lang.Number) r9
                int r6 = r9.intValue()
                java.lang.String r7 = "item"
                kotlin.jvm.internal.l.g(r0, r7)
                r7 = r6 & 6
                if (r7 != 0) goto L28
                r7 = r6 & 8
                if (r7 != 0) goto L1e
                boolean r7 = r3.O(r0)
                goto L22
            L1e:
                boolean r7 = r3.C(r0)
            L22:
                if (r7 == 0) goto L26
                r7 = 4
                goto L27
            L26:
                r7 = 2
            L27:
                r6 = r6 | r7
            L28:
                r7 = r6 & 19
                r8 = 18
                if (r7 != r8) goto L39
                boolean r7 = r3.j()
                if (r7 != 0) goto L35
                goto L39
            L35:
                r3.I()
                goto L44
            L39:
                float r1 = p302oc.b.f67353x
                r6 = r6 & 14
                r4 = r6 | 48
                r5 = 4
                r2 = 0
                p322pc.O.a(r0, r1, r2, r3, r4, r5)
            L44:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    static {
            nc.o$a r0 = nc.o.a.f65855a
            H0.h r1 = new H0.h
            r2 = 471786904(0x1c1ee598, float:5.257456E-22)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p281nc.o.f65854a = r1
            return
    }
}

package p322pc;

/* JADX INFO: renamed from: pc.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5697a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f68460a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.h f68461b = null;

    /* JADX INFO: renamed from: pc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0803a implements p308oi.q<java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p322pc.C5697a.C0803a f68462a = null;

        static {
                pc.a$a r0 = new pc.a$a
                r0.<init>()
                p322pc.C5697a.C0803a.f68462a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(java.lang.Integer r1, p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                r1.intValue()
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                java.lang.Number r3 = (java.lang.Number) r3
                int r0 = r3.intValue()
                r0 = r0 & 17
                r1 = 16
                if (r0 != r1) goto L1e
                boolean r0 = r2.j()
                if (r0 != 0) goto L1a
                goto L1e
            L1a:
                r2.I()
                goto L23
            L1e:
                r0 = 0
                r1 = 0
                p322pc.C5711o.a(r0, r2, r1)
            L23:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: pc.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<p263mc.InterfaceC5482a, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p322pc.C5697a.b f68463a = null;

        static {
                pc.a$b r0 = new pc.a$b
                r0.<init>()
                p322pc.C5697a.b.f68463a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(p263mc.InterfaceC5482a r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r1 = this;
                mc.a r2 = (p263mc.InterfaceC5482a) r2
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r1 = r4.intValue()
                java.lang.String r4 = "item"
                kotlin.jvm.internal.l.g(r2, r4)
                r4 = r1 & 6
                if (r4 != 0) goto L26
                r4 = r1 & 8
                if (r4 != 0) goto L1c
                boolean r4 = r3.O(r2)
                goto L20
            L1c:
                boolean r4 = r3.C(r2)
            L20:
                if (r4 == 0) goto L24
                r4 = 4
                goto L25
            L24:
                r4 = 2
            L25:
                r1 = r1 | r4
            L26:
                r4 = r1 & 19
                r0 = 18
                if (r4 != r0) goto L37
                boolean r4 = r3.j()
                if (r4 != 0) goto L33
                goto L37
            L33:
                r3.I()
                goto L40
            L37:
                float r4 = p302oc.b.f67331a
                r1 = r1 & 14
                r1 = r1 | 48
                p322pc.C5717v.a(r2, r3, r1)
            L40:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    static {
            pc.a$a r0 = p322pc.C5697a.C0803a.f68462a
            H0.h r1 = new H0.h
            r2 = -409003943(0xffffffffe79f1859, float:-1.5026108E24)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p322pc.C5697a.f68460a = r1
            pc.a$b r0 = p322pc.C5697a.b.f68463a
            H0.h r1 = new H0.h
            r2 = 120365175(0x72ca077, float:1.2986998E-34)
            r1.<init>(r2, r0, r3)
            p322pc.C5697a.f68461b = r1
            return
    }
}
